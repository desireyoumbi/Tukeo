<?php

namespace App\Http\Controllers;

use App\Models\StudentRegistry;
use App\Models\User;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Hash;

class AuthController extends Controller
{
    /**
     * register de l'admin uniquement 
     */
    public function Register(Request $request)
    {
        $data = $request->validate([
            'name' => 'required|string|max:255',
            'prenom' => 'required|string|max:255',
            'email' => 'required|email|unique:users,email',
            'password' => 'required|string|min:8',
            'telephone' => 'required|string',
        ]);

        // ajouter les champs necessaires
        $data['role'] = 'admin';
        //  hacher le mot de passe 
        $data['password'] = Hash::make($data['password']);


        // creer le user 
        $user = User::create($data);

        return response()->json([
            "message" => "success",
            'data' => $user
        ], 201);
    }

    /**
     * login of student and admin 
     */


    public function Login(Request $request)
    {
        $data = $request->validate([
            'email' => 'required|email',
            'password' => 'required|string',
        ]);

        if (Auth::attempt($data)) {

            $user = Auth::user();

            // creation du token 
            $token = Auth::user()->createToken('tikeo-token')->plainTextToken;



            return response()->json([
                'message' => 'Connexion réussie',
                'token' => $token,
                'data' => $user
            ], 200);
        }

        return response()->json([
            'message' => 'Email ou mot de passe incorrect'
        ], 401);
    }

    /**
     * deconnexion d'un user
     */

    public function Logout(Request $request)
    {
        $request->user()->currentAccessToken()->delete();

        return response()->json([
            'message' => 'Déconnexion réussie'
        ], 200);
    }
}
