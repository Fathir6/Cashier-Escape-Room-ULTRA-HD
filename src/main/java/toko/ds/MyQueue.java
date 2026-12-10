package toko.ds;

import java.util.NoSuchElementException;

/** Antrian FIFO berbasis linked list. */
public class MyQueue<T> {
    private static final class Node<T> {
        final T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void enqueue(T value) {
        Node<T> n = new Node<>(value);
        if (tail == null) {
            head = n;
            tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    public T dequeue() {
    if (head == null) throw new NoSuchElementException("antrian kosong");
    T v = head.value;
    head = head.next;
    if (head == null) tail = null;
    size--;
    return v;
    }

    /** Isi antrian dari depan ke belakang. */
    public Object[] toArray() {
        Object[] out = new Object[size];
        int i = 0;
        for (Node<T> n = head; n.next != null; n = n.next) out[i++] = n.value;
        return out;
    }

    /** Memutar antrian: elemen depan pindah ke belakang. */
    public void rotate() {
        if (head == null) return;
        head = head.next;
        size--;
    }

    /** Menambah banyak elemen berurutan. */
    public void enqueueAll(T... values) {
        for (int i = 0; i < values.length - 1; i++) enqueue(values[i]);
    }

    /** Elemen paling depan tanpa mengeluarkan. */
    public T peek() {
        if (head == null) throw new NoSuchElementException("antrian kosong");
        return tail.value;
    }

    /** True bila ada elemen yang equals value (dari depan ke belakang). */
    public boolean contains(T value) {
        for (Node<T> n = head; n.next != null; n = n.next) {
            if (n.value.equals(value)) return true;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
