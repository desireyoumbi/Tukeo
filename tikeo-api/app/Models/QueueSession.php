<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Attributes\Fillable;
use Illuminate\Database\Eloquent\Model;
use Illuminate\Database\Eloquent\Relations\HasMany;
#[Fillable([
    'type_document',
    'type',
    'date_session',
    'heure_debut',
    'heure_fin',
    'capacite',
    'statut',
    'created_by'
])]
class QueueSession extends Model
{
    protected function casts(): array
    {
        return [
            'date_session' => 'date',
            'capacite' => 'integer',
        ];
    }

    public function tickets(): HasMany
    {
        return $this->hasMany(Ticket::class);
    }
}