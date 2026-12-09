package toko;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static toko.testkit.T.assertTrue;

/** Aturan gaya proyek: uang long, output ASCII dengan "\n" eksplisit, I/O UTF-8 eksplisit. */
public class PolicyTest {
    private static List<Path> sources() throws IOException {
        try (Stream<Path> s = Files.walk(Path.of("src", "main", "java"))) {
            return s.filter(p -> p.toString().endsWith(".java")).collect(Collectors.toList());
        }
    }

    private static void banned(String regex, String why) throws IOException {
        Pattern p = Pattern.compile(regex);
        for (Path f : sources()) {
            String text = Files.readString(f, StandardCharsets.UTF_8)
                .replaceAll("(?s)/\\*.*?\\*/", " ").replaceAll("//[^\\n]*", " ")
                .replaceAll("\"(\\\\.|[^\"\\\\])*\"", "\"\"");
            assertTrue(!p.matcher(text).find(), f + ": " + why);
        }
    }

    public static void testUangTidakPakaiDesimal() throws IOException {
        banned("\\b(double|float|Double|Float|BigDecimal)\\b|\\d\\.\\d", "uang harus long, tanpa double/float");
    }

    public static void testOutputAscii() throws IOException {
        for (Path f : sources()) {
            String text = Files.readString(f, StandardCharsets.UTF_8);
            for (int i = 0; i < text.length(); i++) {
                assertTrue(text.charAt(i) < 128, f + ": karakter non-ASCII di posisi " + i);
            }
        }
    }

    public static void testPemisahBarisEksplisit() throws IOException {
        banned("\\bprintln\\(|lineSeparator|%n", "pakai \"\\n\" eksplisit, bukan println/lineSeparator");
    }

    public static void testTanpaLocale() throws IOException {
        banned("\\bLocale\\b|String\\.format|\\bNumberFormat\\b|\\bDecimalFormat\\b", "format uang tidak boleh bergantung locale");
    }

    public static void testIoUtf8Eksplisit() throws IOException {
        banned("new FileReader\\(|new FileWriter\\(|new PrintWriter\\(\\s*\"|new Scanner\\(\\s*new File", "file I/O harus UTF-8 eksplisit");
    }
}
