<?php

namespace App\Http\Controllers;

use App\Models\QueueSession;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;

class QueueSessionController extends Controller
{
    public function index()
    {
        $sessions = QueueSession::where('statut', 'ouverte')->get();

        return response()->json([
            'data' => $sessions
        ], 200);
    }


    public function store(Request $request)
    {
        $data = $request->validate([
            'type_document' => 'required|string|max:255',
            'type' => 'required|in:normal,rattrapage',
            'date_session' => 'required|date',
            'heure_debut' => 'required|date_format:H:i',
            'heure_fin' => 'nullable|date_format:H:i',
            'capacite' => 'required|integer|min:1',
        ]);

        $data['created_by'] = Auth::id();

        $session = QueueSession::create($data);

        return response()->json([
            'message' => 'Session créée avec succès',
            'data' => $session
        ], 201);
    }

    public function show($id)
{
    $session = QueueSession::findOrFail($id);

    return response()->json([
        'data' => $session
    ], 200);
}

public function update(Request $request, $id)
{
    $session = QueueSession::findOrFail($id);

    $data = $request->validate([
        'type_document' => 'sometimes|required|string|max:255',
        'type' => 'sometimes|required|in:normal,rattrapage',
        'date_session' => 'sometimes|required|date',
        'heure_debut' => 'sometimes|required|date_format:H:i',
        'heure_fin' => 'nullable|date_format:H:i',
        'capacite' => 'sometimes|required|integer|min:1',
        'statut' => 'sometimes|required|in:ouverte,fermee,terminee',
    ]);

    $session->update($data);

    return response()->json([
        'message' => 'Session modifiée avec succès',
        'data' => $session
    ], 200);
}


public function destroy($id)
{
    $session = QueueSession::findOrFail($id);

    $session->delete();

    return response()->json([
        'message' => 'Session supprimée avec succès'
    ], 200);
}
}
