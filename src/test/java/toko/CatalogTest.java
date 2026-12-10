package toko;

import static toko.testkit.T.assertEquals;

public class CatalogTest {
    public static void testRemoveBarangAdaMengembalikanTrue() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras 5kg", 68000, 20));
        assertEquals(true, c.remove("A1"));
    }

    public static void testRemoveBarangTidakAdaMengembalikanFalse() {
        Catalog c = new Catalog();
        assertEquals(false, c.remove("ZZ"));
    }
}