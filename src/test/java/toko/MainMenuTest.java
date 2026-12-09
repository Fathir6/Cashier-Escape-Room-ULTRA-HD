package toko;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;

import static toko.testkit.T.assertTrue;

public class MainMenuTest {
    private static String jalankan(String input) throws IOException {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        Main.run(new BufferedReader(new StringReader(input)), new PrintStream(buf, true, StandardCharsets.UTF_8));
        return buf.toString(StandardCharsets.UTF_8);
    }

    public static void testMenuTampilDanBisaKeluar() throws IOException {
        String out = jalankan("0\n");
        assertTrue(out.contains("=== KASIR TOKO ==="), "judul menu tidak ada");
        assertTrue(out.contains("1. Lihat katalog"), "menu 1 tidak ada");
        assertTrue(out.contains("0. Keluar"), "menu 0 tidak ada");
    }

    public static void testPilihanTidakValid() throws IOException {
        assertTrue(jalankan("abc\n0\n").contains("Pilihan tidak valid."), "harus menolak input bukan angka");
    }

    public static void testInputHabisTanpaCrash() throws IOException {
        jalankan("");
    }
}
