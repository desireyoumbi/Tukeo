
<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration
{
    public function up(): void
    {
        Schema::create('queue_sessions', function (Blueprint $table) {
            $table->id();

            $table->string('type_document');
            $table->enum('type', ['normal', 'rattrapage']);
            $table->date('date_session');
            $table->time('heure_debut');
            $table->time('heure_fin')->nullable();
            $table->integer('capacite');

            $table->enum('statut', ['ouverte', 'fermee', 'terminee'])
                  ->default('ouverte');

            $table->foreignId('created_by')
                  ->constrained('users');

            $table->timestamps();
        });
    }

    public function down(): void
    {
        Schema::dropIfExists('queue_sessions');
    }
};
