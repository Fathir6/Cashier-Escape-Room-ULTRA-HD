package toko;

import static toko.testkit.T.assertEquals;

public class MoneyTest {
    public static void testNol() {
        assertEquals("Rp0", Money.format(0));
    }

    public static void testRatusan() {
        assertEquals("Rp999", Money.format(999));
    }

    public static void testRibuan() {
        assertEquals("Rp1.500", Money.format(1500));
    }
}
