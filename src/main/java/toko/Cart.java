package toko;

import toko.ds.AvlMap;
import toko.ds.MyMap;
import toko.ds.MyStack;

import java.util.NoSuchElementException;

/** Keranjang belanja dengan undo. Baris keranjang terurut menurut SKU. */
public class Cart {
    private record Op(String sku, int delta) {}

    private final Catalog catalog;
    private final MyMap<String, Integer> lines = new AvlMap<>();
    private final MyStack<Op> history = new MyStack<>();
    private int discountPercent;

    public Cart(Catalog catalog) {
        this.catalog = catalog;
    }

    public void add(String sku, int qty) {
        if (qty <= 0) throw new IllegalArgumentException("qty harus positif");
        catalog.find(sku);
        Integer cur = lines.get(sku);
        lines.put(sku, (cur == null ? 0 : cur) + qty);
        history.push(new Op(sku, qty));
    }

    public void remove(String sku) {
        Integer q = lines.remove(sku);
        if (q == null) throw new NoSuchElementException("tidak ada di keranjang: " + sku);
        history.push(new Op(sku, -q));
    }

    /** Membatalkan operasi terakhir; false jika tidak ada riwayat. */
    public boolean undo() {
        Op op = history.pop();
        Integer cur = lines.get(op.sku());
        int now = (cur == null ? 0 : cur) - op.delta();
        if (now < 0) lines.remove(op.sku());
        else lines.put(op.sku(), now);
        return true;
    }

    public void setDiscountPercent(int pct) {
        if (pct < 0 || pct > 100) throw new IllegalArgumentException("diskon 0..100");
        discountPercent = pct;
    }

    public MyMap<String, Integer> lines() {
        return lines;
    }

    public long subtotal() {
        long sum = 0;
        for (String sku : lines.keys()) sum += catalog.find(sku).price() * lines.get(sku);
        return sum;
    }

    public long total() {
        long sub = subtotal();
        return sub - sub * discountPercent / 100;
    }
}
