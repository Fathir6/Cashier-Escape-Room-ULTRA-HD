package toko;

import toko.ds.AvlMap;

import java.util.List;

import static toko.testkit.T.assertEquals;

public class AvlMapTest {
    public static void testKeysTerurut() {
        AvlMap<Integer, String> m = new AvlMap<>();
        for (int i = 1; i <= 7; i++) m.put(i, "v" + i);
        assertEquals(List.of(1, 2, 3, 4, 5, 6, 7), m.keys());
        assertEquals(7, m.size());
    }

    public static void testRemove() {
        AvlMap<Integer, String> m = new AvlMap<>();
        for (int i = 1; i <= 5; i++) m.put(i, "v" + i);
        assertEquals("v3", m.remove(3));
        assertEquals(4, m.size());
        assertEquals(List.of(1, 2, 4, 5), m.keys());
    }
}
