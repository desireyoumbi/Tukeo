<?php

namespace App\Http\Controllers;

use App\Models\QueueSession;
use App\Models\Ticket;
use Illuminate\Http\Request;

class TicketController extends Controller
{
    public function index()
    {
        $tickets = Ticket::where('user_id', auth()->id())
            ->with('queueSession')
            ->get();

        return response()->json([
            'data' => $tickets
        ], 200);
    }

    public function store(Request $request)
    {
        $data = $request->validate([
            'queue_session_id' => 'required|exists:queue_sessions,id',
        ]);

        $session = QueueSession::findOrFail($data['queue_session_id']);

        // Vérifier que la session est ouverte
        if ($session->statut !== 'ouverte') {
            return response()->json([
                'message' => 'Cette session est fermée.'
            ], 422);
        }

        // Vérifier que l'étudiant n'a pas déjà réservé
        $existingTicket = Ticket::where('user_id', auth()->id())
            ->where('queue_session_id', $session->id)
            ->first();

        if ($existingTicket) {
            return response()->json([
                'message' => 'Vous avez déjà réservé dans cette session.'
            ], 409);
        }

        // Vérifier la capacité de la session
        $nombreTickets = Ticket::where('queue_session_id', $session->id)
            ->where('statut', '!=', 'annule')
            ->count();

        if ($nombreTickets >= $session->capacite) {
            return response()->json([
                'message' => 'Cette session a atteint sa capacité maximale.'
            ], 422);
        }

        // Générer le prochain numéro
        $numero = (Ticket::where('queue_session_id', $session->id)
            ->max('numero') ?? 0) + 1;

        $ticket = Ticket::create([
            'user_id' => auth()->id(),
            'queue_session_id' => $session->id,
            'numero' => $numero,
        ]);

        return response()->json([
            'message' => 'Réservation effectuée avec succès.',
            'data' => $ticket
        ], 201);
    }

    public function show($id)
    {
        $ticket = Ticket::where('user_id', auth()->id())
            ->with('queueSession')
            ->findOrFail($id);

        return response()->json([
            'data' => $ticket
        ], 200);
    }

    public function destroy($id)
    {
        $ticket = Ticket::where('user_id', auth()->id())
            ->findOrFail($id);

        if ($ticket->statut !== 'en_attente') {
            return response()->json([
                'message' => 'Ce ticket ne peut plus être annulé.'
            ], 422);
        }

        $ticket->update([
            'statut' => 'annule'
        ]);

        return response()->json([
            'message' => 'Réservation annulée avec succès.'
        ], 200);
    }


    public function indexBySession($sessionId)
    {
        $session = QueueSession::findOrFail($sessionId);

        $tickets = Ticket::where('queue_session_id', $sessionId)
            ->with('user')
            ->orderBy('numero')
            ->get();

        return response()->json([
            'session' => $session,
            'data' => $tickets
        ], 200);
    }

    public function callNext($sessionId)
    {
        $ticket = Ticket::where('queue_session_id', $sessionId)
            ->where('statut', 'en_attente')
            ->orderBy('numero')
            ->first();

        if (!$ticket) {
            return response()->json([
                'message' => 'Aucun étudiant en attente.'
            ], 404);
        }

        $ticket->update([
            'statut' => 'appele',
            'appele_at' => now()
        ]);

        return response()->json([
            'message' => 'Étudiant appelé avec succès.',
            'data' => $ticket->load('user')
        ], 200);
    }

    public function scanQrCode($sessionId)
    {
        $ticket = Ticket::where('user_id', auth()->id())
            ->where('queue_session_id', $sessionId)
            ->first();

        if (!$ticket) {
            return response()->json([
                'message' => 'Aucune réservation trouvée.'
            ], 404);
        }

        if ($ticket->statut !== 'appele') {
            return response()->json([
                'message' => 'Vous ne pouvez pas scanner le QR Code pour le moment.'
            ], 403);
        }

        if ($ticket->scanned_at !== null) {
            return response()->json([
                'message' => 'QR Code déjà scanné.'
            ], 409);
        }

        $ticket->update([
            'scanned_at' => now()
        ]);

        return response()->json([
            'message' => 'QR Code scanné avec succès.',
            'data' => $ticket
        ], 200);
    }

    public function sign(Request $request, $id)
    {
        $request->validate([
            'signature' => 'required|image|mimes:png,jpg,jpeg|max:2048'
        ]);

        $ticket = Ticket::where('user_id', auth()->id())
            ->findOrFail($id);

        if ($ticket->statut !== 'appele' || !$ticket->scanned_at) {
            return response()->json([
                'message' => 'Vous devez être appelé et scanner le QR Code avant de signer.'
            ], 403);
        }

        if ($ticket->signature_path !== null) {
            return response()->json([
                'message' => 'Vous avez déjà signé.'
            ], 409);
        }

        $path = $request->file('signature')
            ->store('signatures', 'public');

        $ticket->update([
            'signature_path' => $path,
            'statut' => 'servi',
            'servi_at' => now()
        ]);

        // Appeler automatiquement le prochain étudiant
        $nextTicket = Ticket::where('queue_session_id', $ticket->queue_session_id)
            ->where('statut', 'en_attente')
            ->orderBy('numero')
            ->first();

        if ($nextTicket) {
            $nextTicket->update([
                'statut' => 'appele',
                'appele_at' => now()
            ]);
        }

        return response()->json([
            'message' => 'Signature enregistrée. Service terminé.',
            'ticket_servi' => $ticket,
            'prochain_etudiant' => $nextTicket
        ], 200);
    }

    public function skipToNext($sessionId)
    {
        $currentTicket = Ticket::where('queue_session_id', $sessionId)
            ->where('statut', 'appele')
            ->orderBy('numero')
            ->first();

        if (!$currentTicket) {
            return response()->json([
                'message' => 'Aucun étudiant actuellement appelé.'
            ], 404);
        }

        $currentTicket->update([
            'statut' => 'absent'
        ]);

        $nextTicket = Ticket::where('queue_session_id', $sessionId)
            ->where('statut', 'en_attente')
            ->orderBy('numero')
            ->first();

        if ($nextTicket) {
            $nextTicket->update([
                'statut' => 'appele',
                'appele_at' => now()
            ]);
        }

        return response()->json([
            'message' => 'Étudiant marqué absent.',
            'etudiant_absent' => $currentTicket,
            'prochain_etudiant' => $nextTicket
        ], 200);
    }
}
