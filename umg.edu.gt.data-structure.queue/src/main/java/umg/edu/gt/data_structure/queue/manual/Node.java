package umg.edu.gt.data_structure.queue.manual;

/**
 * Nodo enlazado simple.
 *
 * Importante: se deja con visibilidad de paquete para no exponer nodos al consumidor.
 */
final class Node<T> {
    final T value;
    Node<T> next;

    Node(T value) {
        this.value = value;
    }
}
