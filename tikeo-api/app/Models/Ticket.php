<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Attributes\Fillable;
use Illuminate\Database\Eloquent\Model;
use Illuminate\Database\Eloquent\Relations\BelongsTo;

#[Fillable([
    'user_id',
    'queue_session_id',
    'numero',
    'statut',
    'signature_path',
    'appele_at',
    'scanned_at',
    'servi_at'
])]
class Ticket extends Model
{
    protected function casts(): array
    {
        return [
            'numero' => 'integer',
        ];
    }

    public function user(): BelongsTo
    {
        return $this->belongsTo(User::class);
    }

    public function queueSession(): BelongsTo
    {
        return $this->belongsTo(QueueSession::class);
    }
}