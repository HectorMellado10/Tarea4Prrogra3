package umg.edu.gt.queuehandler;

import umg.edu.gt.queuehandler.model.Song;
import umg.edu.gt.queuehandler.player.PlaybackManager;
import umg.edu.gt.queuehandler.util.SimpleLogger;

/**
 * Punto de entrada para ejecutar desde consola.
 */
public class Main {

    public static void main(String[] args) {
        PlaybackManager manager = new PlaybackManager();

        // Demo por defecto: playlist "humana" para evidenciar prioridad + FIFO
        // Reglas de negocio:
        // - Prioridad 1 (alta) se reproduce antes que prioridad 2 (normal)
        // - Dentro de cada prioridad se respeta FIFO
        // - addNext() simula "Play next" (se consume antes que cualquier otra)
        // - Se intenta agregar un duplicado a propósito para evidenciar la validación

        // High priority (p=1)
        int sickoMode = manager.randomDurationSeconds();
        int titi = manager.randomDurationSeconds();
        manager.addSong(new Song("SICKO MODE", "Travis Scott", sickoMode, 1));
        manager.addSong(new Song("Tití Me Preguntó", "Bad Bunny", titi, 1));

        // Normal priority (p=2)
        int blindingLights = manager.randomDurationSeconds();
        int bankAccount = manager.randomDurationSeconds();
        int goosebumps = manager.randomDurationSeconds();
        int dakiti = manager.randomDurationSeconds();
        int starboy = manager.randomDurationSeconds();
        int aLot = manager.randomDurationSeconds();

        manager.addSong(new Song("Blinding Lights", "The Weeknd", blindingLights, 2));
        manager.addSong(new Song("Bank Account", "21 Savage", bankAccount, 2));
        manager.addSong(new Song("goosebumps", "Travis Scott", goosebumps, 2));
        manager.addSong(new Song("DÁKITI", "Bad Bunny", dakiti, 2));
        manager.addSong(new Song("Starboy", "The Weeknd", starboy, 2));
        manager.addSong(new Song("a lot", "21 Savage", aLot, 2));

        // Extensión: insertar "al frente" (se reproduce antes que cualquier otra)
        manager.addNext(new Song("HIGHEST IN THE ROOM", "Travis Scott", manager.randomDurationSeconds(), 2));

        // Extensión: validación de duplicados (esta se ignora)
        manager.addSong(new Song("goosebumps", "Travis Scott", goosebumps, 2));

        SimpleLogger.log("Queued songs total: " + manager.queuedSongs());

        // Reproducción segundo a segundo
        manager.playAll();

        // Historial (solo muestra un resumen para no spamear demasiado)
        SimpleLogger.log("History size: " + manager.getHistory().size());
        if (!manager.getHistory().isEmpty()) {
            Song last = manager.getHistory().get(manager.getHistory().size() - 1);
            SimpleLogger.log("Last played: " + last.getTitle() + " - " + last.getArtist());
        }
    }
}
