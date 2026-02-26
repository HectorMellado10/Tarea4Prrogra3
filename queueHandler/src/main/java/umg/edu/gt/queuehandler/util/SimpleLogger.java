package umg.edu.gt.queuehandler.util;

/**
 * Logger sencillo (sin librerías externas) para cumplir la restricción del proyecto.
 * Formato intencionalmente alineado al enunciado: "[LOG] ..."
 */
public final class SimpleLogger {

    private SimpleLogger() {
        // utility
    }

    public static void log(String message) {
        System.out.println("[LOG] " + message);
    }
}
