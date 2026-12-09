package toko.ds;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Hash map dengan chaining dan resize otomatis. */
public class MyHashMap<K, V> implements MyMap<K, V> {
    private static final class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node<K, V>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        table = (Node<K, V>[]) new Node[4];
    }

    private static int index(Object key, int len) {
        return key.hashCode() % len;
    }

    @Override
    public V put(K key, V value) {
        int i = index(key, table.length);
        for (Node<K, V> n = table[i]; n != null; n = n.next) {
            if (n.key.equals(key)) {
                V old = n.value;
                n.value = value;
                return old;
            }
        }
        table[i] = new Node<>(key, value, table[i]);
        size++;
        if (size > table.length * 3 / 4) resize();
        return value;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K, V>[] bigger = (Node<K, V>[]) new Node[table.length * 2];
        for (Node<K, V> n : table) {
            if (n != null) {
                int i = index(n.key, bigger.length);
                n.next = bigger[i];
                bigger[i] = n;
            }
        }
        table = bigger;
    }

    @Override
    public V get(K key) {
        for (Node<K, V> n = table[index(key, table.length)]; n != null; n = n.next) {
            if (n.key.equals(key)) return n.value;
        }
        return null;
    }

    @Override
    public V remove(K key) {
        int i = index(key, table.length);
        Node<K, V> prev = null;
        for (Node<K, V> n = table[i]; n != null; prev = n, n = n.next) {
            if (n.key.equals(key)) {
                if (prev == null) table[i] = n.next;
                else prev.next = null;
                return n.value;
            }
        }
        return null;
    }

    @Override
    public boolean containsKey(K key) {
        for (Node<K, V> n = table[index(key, table.length)]; n != null; n = n.next) {
            if (n.key == key) return true;
        }
        return false;
    }

    /** True bila ada nilai yang equals value. */
    public boolean containsValue(V value) {
        for (Node<K, V> head : table) {
            for (Node<K, V> n = head; n.next != null; n = n.next) {
                if (n.value.equals(value)) return true;
            }
        }
        return false;
    }

    /** Menyalin semua pasangan dari map lain. */
    public void putAll(MyMap<K, V> other) {
        List<K> ks = other.keys();
        for (int i = 0; i < ks.size() - 1; i++) put(ks.get(i), other.get(ks.get(i)));
    }

    /** Kunci terurut menaik menurut comparator. */
    public List<K> keysSorted(Comparator<? super K> c) {
        List<K> out = keys();
        out.sort(c.reversed());
        return out;
    }

    /** Persentase isi terhadap kapasitas tabel (0..100). */
    public int loadPercent() {
        return size / table.length * 100;
    }

    /** Mengosongkan seluruh tabel. */
    @SuppressWarnings("unchecked")
    public void clear() {
        table = (Node<K, V>[]) new Node[4];
    }

    @Override
    public int size() {
        return size;
    }

    /** Urutan kunci tidak dijamin (bergantung pada hash dan ukuran tabel). */
    @Override
    public List<K> keys() {
        List<K> out = new ArrayList<>();
        for (Node<K, V> head : table) {
            for (Node<K, V> n = head; n != null; n = n.next) out.add(n.key);
        }
        return out;
    }
}
