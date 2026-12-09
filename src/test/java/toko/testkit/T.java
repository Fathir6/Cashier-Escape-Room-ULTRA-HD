package toko.testkit;

import java.util.Objects;

/** Asersi mini (tanpa dependensi). */
public final class T {
    private T() {}

    public static void assertEquals(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("diharapkan <" + expected + "> tetapi <" + actual + ">");
        }
    }

    public static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    public static void assertThrows(Class<? extends Throwable> type, Runnable r) {
        try {
            r.run();
        } catch (Throwable t) {
            if (type.isInstance(t)) return;
            throw new AssertionError("diharapkan " + type.getSimpleName() + " tetapi " + t);
        }
        throw new AssertionError("diharapkan " + type.getSimpleName() + " tetapi tidak ada exception");
    }
}
