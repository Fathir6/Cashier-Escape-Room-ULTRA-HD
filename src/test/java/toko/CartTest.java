package toko;

import static toko.testkit.T.assertEquals;

public class CartTest {
    private static Catalog catalog() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 68000, 5));
        c.add(new Item("B2", "Minyak", 17500, 5));
        return c;
    }

    public static void testTotalTanpaDiskon() {
        Cart cart = new Cart(catalog());
        cart.add("A1", 2);
        cart.add("B2", 1);
        assertEquals(153500L, cart.total());
    }

    public static void testUndoTambah() {
        Cart cart = new Cart(catalog());
        cart.add("A1", 2);
        cart.undo();
        assertEquals(0L, cart.subtotal());
    }
}
