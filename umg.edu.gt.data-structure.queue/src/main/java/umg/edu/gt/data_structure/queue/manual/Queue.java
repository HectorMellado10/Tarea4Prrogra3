package umg.edu.gt.data_structure.queue.manual;

/**
 * Cola FIFO implementada desde cero usando nodos enlazados.
 *
 * Reglas:
 * - enqueue O(1) (usa tail)
 * - dequeue O(1) (usa head)
 * - no expone nodos internos
 */
public class Queue<T> {

    // Referencias privadas obligatorias
    private Node<T> head; // primero en salir
    private Node<T> tail; // último en entrar

    // Variable interna size
    private int size;

    /**
     * Inserta un elemento al final de la cola. O(1)
     */
    public void enqueue(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Queue does not accept null items");
        }

        Node<T> node = new Node<>(item);
        if (isEmpty()) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    /**
     * Elimina y retorna el primer elemento de la cola. O(1)
     */
    public T dequeue() throws EmptyQueueException {
        if (isEmpty()) {
            throw new EmptyQueueException("Cannot dequeue from an empty queue");
        }

        T value = head.value;
        head = head.next;

        // si quedó vacía, tail también debe ser null
        if (head == null) {
            tail = null;
        }

        size--;
        return value;
    }

    /**
     * Retorna el primer elemento sin eliminarlo.
     */
    public T peek() throws EmptyQueueException {
        if (isEmpty()) {
            throw new EmptyQueueException("Cannot peek an empty queue");
        }
        return head.value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
