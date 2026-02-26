package umg.edu.gt.data_structure.queue.manual;

/**
 * Excepción controlada que se lanza cuando se intenta operar sobre una cola vacía.
 */
public class EmptyQueueException extends Exception {
    public EmptyQueueException(String message) {
        super(message);
    }
}
