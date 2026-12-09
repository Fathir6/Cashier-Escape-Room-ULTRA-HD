package toko;

/** Barang di katalog. */
public record Item(String sku, String name, long price, int stock) {
    public Item {
        if (sku == null || sku.isEmpty()) throw new IllegalArgumentException("sku kosong");
        if (price < 0) throw new IllegalArgumentException("harga negatif");
        if (stock < 0) throw new IllegalArgumentException("stok negatif");
    }
}
