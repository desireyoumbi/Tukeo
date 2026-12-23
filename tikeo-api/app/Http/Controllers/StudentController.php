<?php

namespace App\Http\Controllers;

use App\Models\StudentRegistry;
use App\Models\User;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Hash;

class StudentController extends Controller
{
    /**
     * Display a listing of the resource.
     */

    public function index()
    {
        $students = User::where('role', 'student')->get();

        return response()->json([
            'message' => 'Liste des étudiants récupérée avec succès',
            'data' => $students
        ], 200);
    }


    /**
     * Show the form for creating a new resource.
     */
    public function create()
    {
        //
    }

    /**
     * Store a newly created resource in storage.
     */

    public function store(Request $request)
    {
        $data = $request->validate([
            'name' => 'required|string|max:255',
            'prenom' => 'required|string|max:255',
            'password' => 'required|string|min:8',
            'matricule' => 'required|string|max:8|exists:student_registry,matricule',
            'telephone' => 'nullable|string',
            'email' => 'required|email|unique:users,email'
        ]);

        // Recuperer l'etudiant dans le registre
        $student = StudentRegistry::where(
            'matricule',
            $data['matricule']
        )->first();

        // Verifier que ce matricule n'est pas deja utilise
        if (User::where('student_registry_id', $student->id)->exists()) {
            return response()->json([
                'message' => 'Ce matricule possède déjà un compte.'
            ], 409);
        }

        // Associer le compte au registre
        $data['student_registry_id'] = $student->id;

        // Initialiser le role
        $data['role'] = 'student';

        // Hacher le mot de passe
        $data['password'] = Hash::make($data['password']);

        // Creer le compte
        $user = User::create($data);

        return response()->json([
            'message' => 'Compte étudiant créé avec succès',
            'data' => $user
        ], 201);
    }


    /**
     * Display the specified resource.
     */
    public function show(string $id)
    {
        $user = User::find($id);

        if (!$user) {
            return response()->json([
                'message' => 'Utilisateur introuvable'
            ], 404);
        }

        return response()->json([
            'message' => 'success',
            'data' => $user
        ]);
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit(string $id)
    {
        //
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(Request $request, string $id)
    {
        $user = User::find($id);

        if (!$user) {
            return response()->json([
                'message' => 'Utilisateur introuvable'
            ], 404);
        }

        $data = $request->validate([
            'name' => 'sometimes|required|string|max:255',
            'prenom' => 'sometimes|required|string|max:255',
            'password' => 'sometimes|nullable|string|min:8',
            'telephone' => 'sometimes|nullable|string',
            'email' => 'sometimes|required|email|unique:users,email,' . $id
        ]);

        // Hacher le nouveau mot de passe uniquement s'il est fourni
        if (!empty($data['password'])) {
            $data['password'] = Hash::make($data['password']);
        } else {
            unset($data['password']);
        }

        $user->update($data);

        return response()->json([
            'message' => 'Utilisateur modifié avec succès',
            'data' => $user
        ]);
    }
    /**
     * Remove the specified resource from storage.
     */
    public function destroy(string $id)
    {
        $user = User::find($id);

        if (!$user) {
            return response()->json([
                'message' => 'Utilisateur introuvable'
            ], 404);
        }

        $user->delete();

        return response()->json([
            'message' => 'Utilisateur supprimé avec succès'
        ]);
    }
}
