package umg.edu.gt.queuehandler.player;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

import umg.edu.gt.data_structure.queue.manual.EmptyQueueException;
import umg.edu.gt.data_structure.queue.manual.Queue;
import umg.edu.gt.queuehandler.model.Song;
import umg.edu.gt.queuehandler.util.SimpleLogger;

/**
 * Maneja:
 * - Prioridad (2 colas internas)
 * - Reproducción realista (segundo a segundo)
 * - Extensiones: addNext, contador de canciones, tiempo total, validación de duplicados, barra de progreso.
 */
public class PlaybackManager {

    private final Queue<Song> highPriority;
    private final Queue<Song> normalPriority;

    // Extensión: addNext() -> cola que se consume primero (simula "insertar al frente")
    private final Queue<Song> nextUp;

    // Extensión: historial (en memoria)
    private final List<Song> history;

    // Extensión: validación de duplicados
    private final HashSet<String> uniqueKeys;

    // Extensiones de estadísticas
    private int totalSongsPlayed;
    private int totalSecondsPlayed;

    private final Random random;

    public PlaybackManager() {
        this.highPriority = new Queue<>();
        this.normalPriority = new Queue<>();
        this.nextUp = new Queue<>();
        this.history = new ArrayList<>();
        this.uniqueKeys = new HashSet<>();
        this.random = new Random();
    }

    /**
     * Agrega una canción respetando prioridad.
     */
    public void addSong(Song song) {
        if (song == null) {
            throw new IllegalArgumentException("song is required");
        }

        if (isDuplicate(song)) {
            SimpleLogger.log("Duplicate ignored: " + song.getTitle() + " - " + song.getArtist());
            return;
        }

        if (song.getPriority() == 1) {
            highPriority.enqueue(song);
        } else {
            normalPriority.enqueue(song);
        }

        registerKey(song);
        SimpleLogger.log("Added to queue (p=" + song.getPriority() + "): " + song.getTitle() + " - " + song.getArtist());
    }

    /**
     * Extensión: inserta "al frente" (se reproduce antes que cualquier otra).
     * Implementación: usamos una cola nextUp que se consume primero.
     */
    public void addNext(Song song) {
        if (song == null) {
            throw new IllegalArgumentException("song is required");
        }

        if (isDuplicate(song)) {
            SimpleLogger.log("Duplicate ignored (addNext): " + song.getTitle() + " - " + song.getArtist());
            return;
        }

        nextUp.enqueue(song);
        registerKey(song);
        SimpleLogger.log("Added as NEXT UP: " + song.getTitle() + " - " + song.getArtist());
    }

    public boolean hasSongs() {
        return !(nextUp.isEmpty() && highPriority.isEmpty() && normalPriority.isEmpty());
    }

    public int queuedSongs() {
        return nextUp.size() + highPriority.size() + normalPriority.size();
    }

    public int getTotalSongsPlayed() {
        return totalSongsPlayed;
    }

    public int getTotalSecondsPlayed() {
        return totalSecondsPlayed;
    }

    public List<Song> getHistory() {
        return history;
    }

    /**
     * Simulación realista: reproduce segundo a segundo.
     */
    public void playAll() {
        SimpleLogger.log("Starting playlist...");

        while (hasSongs()) {
            Song song = pullNextSong();
            if (song == null) {
                break; // por seguridad
            }

            SimpleLogger.log("Now playing: " + song.getTitle() + " - " + song.getArtist() + " (" + song.getDurationSeconds() + "s)");

            int duration = song.getDurationSeconds();
            for (int second = 1; second <= duration; second++) {
                String bar = progressBar(second, duration, 10);
                SimpleLogger.log("Playing: " + song.getTitle() + " | " + second + "s / " + duration + "s " + bar);

                sleepOneSecond();
            }

            SimpleLogger.log("Finished: " + song.getTitle());

            totalSongsPlayed++;
            totalSecondsPlayed += duration;
            history.add(song);
        }

        SimpleLogger.log("Playlist finished.");
        SimpleLogger.log("Stats -> Songs played: " + totalSongsPlayed + " | Total time: " + totalSecondsPlayed + "s");
    }

    private Song pullNextSong() {
        try {
            if (!nextUp.isEmpty()) {
                return nextUp.dequeue();
            }
            if (!highPriority.isEmpty()) {
                return highPriority.dequeue();
            }
            if (!normalPriority.isEmpty()) {
                return normalPriority.dequeue();
            }
            return null;
        } catch (EmptyQueueException e) {
            // No debería pasar porque siempre revisamos isEmpty() antes
            throw new IllegalStateException("Queue became empty unexpectedly", e);
        }
    }

    private boolean isDuplicate(Song song) {
        return uniqueKeys.contains(song.uniqueKey());
    }

    private void registerKey(Song song) {
        uniqueKeys.add(song.uniqueKey());
    }

    private void sleepOneSecond() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Extensión: barra de progreso visual.
     */
    private String progressBar(int current, int total, int width) {
        if (total <= 0) {
            return "[----------]";
        }

        int filled = (current * width) / total;
        if (current > 0 && filled == 0) {
            filled = 1;
        }
        if (filled > width) {
            filled = width;
        }

        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int i = 0; i < width; i++) {
            sb.append(i < filled ? '#' : '-');
        }
        sb.append(']');
        return sb.toString();
    }

    /**
     * Utilidad para crear duraciones variadas (5..30) sin repetir siempre la misma.
     */
    public int randomDurationSeconds() {
        return 5 + random.nextInt(26); // 5..30
    }
}
