
<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration
{
    public function up(): void
    {
        Schema::create('tickets', function (Blueprint $table) {
            $table->id();

            $table->foreignId('user_id')
                  ->constrained('users');

            $table->foreignId('queue_session_id')
                  ->constrained('queue_sessions');

            $table->integer('numero');

            $table->enum('statut', [
                'en_attente',
                'appele',
                'servi',
                'absent',
                'annule'
            ])->default('en_attente');

            $table->timestamp('appele_at')->nullable();
            $table->timestamp('scanned_at')->nullable();
            $table->timestamp('servi_at')->nullable();

            $table->string('signature_path')->nullable();

            $table->unique(['user_id', 'queue_session_id']);
            $table->unique(['queue_session_id', 'numero']);

            $table->timestamps();
        });
    }

    public function down(): void
    {
        Schema::dropIfExists('tickets');
    }
};
