<?php

use App\Http\Controllers\AuthController;
use App\Http\Controllers\StudentController;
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
});

Route::middleware(['auth:sanctum', 'admin'])->group(function () {

    Route::get('/students', [StudentController::class, 'index']);

    Route::get('/students/{id}', [StudentController::class, 'show']);

    Route::put('/students/{id}', [StudentController::class, 'update']);

    Route::delete('/students/{id}', [StudentController::class, 'destroy']);

});
