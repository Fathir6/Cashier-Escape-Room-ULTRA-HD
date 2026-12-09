package toko;

import toko.ds.MyQueue;

/** Antrian struk yang menunggu dilayani (FIFO). */
public class OrderQueue {
    private final MyQueue<String> pending = new MyQueue<>();

    public void submit(Cart cart, Catalog catalog) {
        pending.enqueue(Receipt.render(cart, catalog));
    }

    public String serve() {
        return pending.dequeue();
    }

    public int waiting() {
        return pending.size();
    }
}
