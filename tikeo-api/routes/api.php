<?php

use App\Http\Controllers\AuthController;
use App\Http\Controllers\QueueSessionController;
use App\Http\Controllers\StudentController;
use App\Http\Controllers\TicketController;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;


/**
 * ============ Route libre ==============
 *  */ 


// 1 - register
Route::post('/register' , [AuthController::class , 'register']);
Route::post('/registerStudent' , [StudentController::class,'store']);

// 2 - login student and admin
Route::post('/login' , [AuthController::class , 'login']);



/** 
 * connexion securiser
 */

Route::middleware('auth:sanctum')->group(function () {
    Route::post('/logout' , [AuthController::class , 'logout']);

    // sessions organise
    Route::get('/queue-sessions', [QueueSessionController::class, 'index']);
    Route::get('/queue-sessions/{id}', [QueueSessionController::class, 'show']);

    // tiket
     Route::get('/tickets', [TicketController::class, 'index']);
    Route::post('/tickets', [TicketController::class, 'store']);
    Route::get('/tickets/{id}', [TicketController::class, 'show']);
    Route::delete('/tickets/{id}', [TicketController::class, 'destroy']);

    // recevoir le scanne du qr code 
    Route::post('/queue-sessions/{sessionId}/scan', [TicketController::class, 'scanQrCode']);
    // envoyer le QR code 
    Route::post('/tickets/{id}/sign', [TicketController::class, 'sign']);

});

Route::middleware(['auth:sanctum', 'admin'])->group(function () {

    Route::get('/students', [StudentController::class, 'index']);

    Route::get('/students/{id}', [StudentController::class, 'show']);

    Route::put('/students/{id}', [StudentController::class, 'update']);

    Route::delete('/students/{id}', [StudentController::class, 'destroy']);

    // session organisr 
    Route::post('/queue-sessions', [QueueSessionController::class, 'store']);
    Route::put('/queue-sessions/{id}', [QueueSessionController::class, 'update']);
    Route::delete('/queue-sessions/{id}', [QueueSessionController::class, 'destroy']);

    // voir tout les tikets d'une session
    Route::get('/queue-sessions/{sessionId}/tickets', [TicketController::class, 'indexBySession']);
    // appeler le prochain etudiant
    Route::post('/queue-sessions/{sessionId}/call-next', [TicketController::class, 'callNext']);
    // appelle le prochain etudiant
    Route::post('/queue-sessions/{sessionId}/skip-next', [TicketController::class, 'skipToNext']);

});
