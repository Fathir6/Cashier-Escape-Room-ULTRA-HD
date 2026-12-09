package toko.ds;

import java.util.List;

/** Kontrak map buatan sendiri. */
public interface MyMap<K, V> {
    /** Menyimpan pasangan; mengembalikan nilai lama atau null. */
    V put(K key, V value);

    V get(K key);

    /** Menghapus kunci; mengembalikan nilai yang dihapus atau null. */
    V remove(K key);

    boolean containsKey(K key);

    int size();

    List<K> keys();
}
