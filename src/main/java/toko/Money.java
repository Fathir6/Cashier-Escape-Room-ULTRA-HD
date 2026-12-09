package toko;

/** Uang selalu dalam rupiah bulat (long). Tidak memakai locale. */
public final class Money {
    private Money() {}

    /** 1500 -> "Rp1.500". */
    public static String format(long rupiah) {
        long n = Math.abs(rupiah);
        StringBuilder sb = new StringBuilder();
        while (n >= 1000) {
            long g = n % 1000;
            sb.insert(0, "." + (g < 10 ? "00" : g < 100 ? "0" : "") + g);
            n /= 1000;
        }
        sb.insert(0, n);
        return (rupiah < 0 ? "-Rp" : "Rp") + sb;
    }
}
