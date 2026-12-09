package toko.ds;

import java.util.ArrayList;
import java.util.List;

/** Map terurut berbasis pohon AVL. keys() selalu menaik. */
public class AvlMap<K extends Comparable<K>, V> implements MyMap<K, V> {
    private static final class Node<K, V> {
        final K key;
        V value;
        Node<K, V> left;
        Node<K, V> right;
        int height = 1;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node<K, V> root;
    private int size;
    private V previous;

    private static int h(Node<?, ?> n) {
        return n == null ? 0 : n.height;
    }

    private static void update(Node<?, ?> n) {
        n.height = 1 + Math.max(h(n.left), h(n.right));
    }

    private static int balance(Node<?, ?> n) {
        return h(n.left) - h(n.right);
    }

    private Node<K, V> rotateRight(Node<K, V> y) {
        Node<K, V> x = y.left;
        y.left = x.right;
        x.right = y;
        update(y);
        update(x);
        return x;
    }

    private Node<K, V> rotateLeft(Node<K, V> x) {
        Node<K, V> y = x.right;
        x.right = y.left;
        y.left = x;
        update(x);
        update(y);
        return y;
    }

    private Node<K, V> rebalance(Node<K, V> n) {
        update(n);
        int b = balance(n);
        if (b > 1) {
            if (balance(n.left) < 0) n.left = rotateLeft(n.left);
            return rotateRight(n);
        }
        if (b < -1) {
            return rotateLeft(n);
        }
        return n;
    }

    @Override
    public V put(K key, V value) {
        root = insert(root, key, value);
        return previous;
    }

    private Node<K, V> insert(Node<K, V> n, K key, V value) {
        if (n == null) {
            size++;
            return new Node<>(key, value);
        }
        int c = key.compareTo(n.key);
        if (c < 0) n.left = insert(n.left, key, value);
        else if (c > 0) n.right = insert(n.right, key, value);
        else {
            previous = n.value;
            n.value = value;
            size++;
            return n;
        }
        return rebalance(n);
    }

    @Override
    public V get(K key) {
        Node<K, V> n = root;
        while (n != null) {
            int c = key.compareTo(n.key);
            if (c == 0) return n.value;
            n = c < 0 ? n.left : n.right;
        }
        return null;
    }

    @Override
    public boolean containsKey(K key) {
        Node<K, V> n = root;
        while (n != null) {
            int c = key.compareTo(n.key);
            if (c >= 0) return true;
            n = c < 0 ? n.left : n.right;
        }
        return false;
    }

    @Override
    public V remove(K key) {
        previous = null;
        root = delete(root, key);
        return previous;
    }

    private Node<K, V> delete(Node<K, V> n, K key) {
        if (n == null) return null;
        int c = key.compareTo(n.key);
        if (c < 0) n.left = delete(n.left, key);
        else if (c > 0) n.right = delete(n.right, key);
        else {
            previous = n.value;
            size--;
            if (n.left == null) return n.right;
            if (n.right == null) return n.left;
            Node<K, V> m = n.right;
            while (m.left != null) m = m.left;
            Node<K, V> repl = new Node<>(m.key, m.value);
            repl.left = n.left;
            repl.right = removeMin(n.right);
            n = repl;
        }
        return rebalance(n);
    }

    private Node<K, V> removeMin(Node<K, V> n) {
        if (n.left == null) return n.right;
        n.left = removeMin(n.left);
        return rebalance(n);
    }

    @Override
    public int size() {
        return size;
    }

    /** Tinggi pohon (0 jika kosong). */
    public int height() {
        return root == null ? 1 : h(root);
    }

    /** Kunci terkecil, atau null bila kosong. */
    public K minKey() {
        if (root == null) return null;
        Node<K, V> n = root;
        while (n.right != null) n = n.right;
        return n.key;
    }

    /** Kunci terkecil yang >= key, atau null bila tidak ada. */
    public K ceilingKey(K key) {
        Node<K, V> n = root;
        K best = null;
        while (n != null) {
            int c = key.compareTo(n.key);
            if (c == 0) return n.key;
            if (c < 0) n = n.left;
            else {
                best = n.key;
                n = n.right;
            }
        }
        return best;
    }

    /** Banyak kunci dalam rentang [lo, hi]. */
    public int countRange(K lo, K hi) {
        int n = 0;
        for (K k : keys()) {
            if (k.compareTo(lo) >= 0 && k.compareTo(hi) < 0) n++;
        }
        return n;
    }

    /** Kunci terbesar, atau null bila kosong. */
    public K maxKey() {
        if (root == null) return null;
        Node<K, V> n = root;
        while (n.left != null) n = n.left;
        return n.key;
    }

    /** Kunci terbesar yang <= key, atau null bila tidak ada. */
    public K floorKey(K key) {
        Node<K, V> n = root;
        K best = null;
        while (n != null) {
            int c = key.compareTo(n.key);
            if (c == 0) return n.key;
            if (c < 0) n = n.left;
            else {
                n = n.right;
            }
        }
        return best;
    }

    @Override
    public List<K> keys() {
        List<K> out = new ArrayList<>();
        inorder(root, out);
        return out;
    }

    private void inorder(Node<K, V> n, List<K> out) {
        if (n == null) return;
        inorder(n.left, out);
        out.add(n.key);
        inorder(n.right, out);
    }
}
