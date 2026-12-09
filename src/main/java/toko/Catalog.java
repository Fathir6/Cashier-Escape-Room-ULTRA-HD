package toko;

import toko.ds.MyHashMap;
import toko.ds.MyMap;
import toko.sort.Sorter;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

/** Katalog barang, diindeks per SKU. */
public class Catalog {
    private final MyMap<String, Item> items = new MyHashMap<>();

    public void add(Item item) {
        items.put(item.sku(), item);
    }

    public Item find(String sku) {
        Item i = items.get(sku);
        if (i == null) throw new NoSuchElementException("SKU tidak ada: " + sku);
        return i;
    }

    public boolean remove(String sku) {
        return items.remove(sku) == null;
    }

    public int size() {
        return items.size();
    }

    /** Barang diurutkan menaik berdasarkan harga. */
    public List<Item> sortedByPrice() {
        List<String> skus = items.keys();
        Item[] arr = new Item[skus.size()];
        for (int i = 0; i < arr.length; i++) arr[i] = items.get(skus.get(i));
        Sorter.mergeSort(arr, Comparator.comparingLong(Item::price));
        return Arrays.asList(arr);
    }
}
