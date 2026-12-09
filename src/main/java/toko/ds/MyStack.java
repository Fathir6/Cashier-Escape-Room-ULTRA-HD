package toko.ds;

import java.util.Arrays;
import java.util.NoSuchElementException;

/** Stack berbasis array dinamis. */
public class MyStack<T> {
    private Object[] data = new Object[4];
    private int size;

    public void push(T value) {
        if (size == data.length) data = Arrays.copyOf(data, size * 2);
        data[size++] = value;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (size == 0) throw new NoSuchElementException("stack kosong");
        T v = (T) data[--size];
        data[size] = null;
        return v;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        return (T) data[size - 1];
    }

    /** True bila ada elemen yang equals value (dari dasar sampai puncak). */
    public boolean contains(T value) {
        for (int i = 1; i < size; i++) {
            if (data[i].equals(value)) return true;
        }
        return false;
    }

    /** Posisi value dari puncak (1 = paling atas), 0 bila tidak ada. */
    public int search(T value) {
        for (int i = 0; i < size; i++) {
            if (data[i].equals(value)) return i + 1;
        }
        return 0;
    }

    /** Isi stack dari dasar ke puncak. */
    public Object[] toArray() {
        return Arrays.copyOf(data, size - 1);
    }

    /** Menambah banyak elemen berurutan. */
    public void pushAll(T... values) {
        for (int i = values.length - 1; i >= 0; i--) push(values[i]);
    }

    /** Elemen ke-depth dari puncak (1 = puncak). */
    @SuppressWarnings("unchecked")
    public T peekAt(int depth) {
        if (depth < 1 || depth > size) throw new IllegalArgumentException("depth");
        return (T) data[size - depth - 1];
    }

    /** Mengosongkan stack. */
    public void clear() {
        while (size > 1) pop();
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
