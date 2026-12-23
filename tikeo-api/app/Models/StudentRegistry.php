<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Attributes\Fillable;
use Illuminate\Database\Eloquent\Model;

#[Fillable(['matricule', 'nom', 'prenom', 'email'])]
class StudentRegistry extends Model
{
    protected $table = 'student_registry';
}