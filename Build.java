import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Build tanpa dependensi. Jalankan dari root repo:
 *   java Build.java test [folder-tes-tambahan ...]
 *   java Build.java run
 * Butuh JDK 17+ (bukan JRE).
 */
public class Build {
    public static void main(String[] args) throws Exception {
        String cmd = args.length > 0 ? args[0] : "test";
        List<Path> testDirs = new ArrayList<>();
        testDirs.add(Path.of("src", "test", "java"));
        for (int i = 1; i < args.length; i++) testDirs.add(Path.of(args[i]));
        Path mainDir = Path.of("src", "main", "java");
        Path out = Path.of("build", "classes");

        if (Files.exists(out)) {
            try (Stream<Path> s = Files.walk(out)) {
                for (Path p : s.sorted(Comparator.reverseOrder()).collect(Collectors.toList())) Files.delete(p);
            }
        }
        Files.createDirectories(out);

        List<Path> sources = new ArrayList<>();
        sources.addAll(javaFiles(mainDir));
        if (cmd.equals("test")) for (Path d : testDirs) sources.addAll(javaFiles(d));

        JavaCompiler jc = ToolProvider.getSystemJavaCompiler();
        if (jc == null) {
            System.out.print("ERROR: butuh JDK 17+ (bukan JRE).\n");
            System.exit(2);
        }
        try (StandardJavaFileManager fm = jc.getStandardFileManager(null, null, StandardCharsets.UTF_8)) {
            Iterable<? extends JavaFileObject> units = fm.getJavaFileObjectsFromPaths(sources);
            List<String> opts = Arrays.asList("--release", "17", "-encoding", "UTF-8", "-d", out.toString());
            JavaCompiler.CompilationTask task;
            try {
                task = jc.getTask(null, fm, null, opts, null, units);
            } catch (IllegalArgumentException e) {
                // JDK tanpa ct.sym: pakai -source/-target sebagai cadangan
                opts = Arrays.asList("-source", "17", "-target", "17", "-Xlint:-options", "-encoding", "UTF-8", "-d", out.toString());
                task = jc.getTask(null, fm, null, opts, null, units);
            }
            if (!task.call()) {
                System.out.print("BUILD GAGAL\n");
                System.exit(2);
            }
        }

        try (URLClassLoader cl = new URLClassLoader(new URL[]{out.toUri().toURL()})) {
            if (cmd.equals("run")) {
                cl.loadClass("toko.Main").getMethod("main", String[].class).invoke(null, (Object) new String[0]);
                return;
            }
            int pass = 0, fail = 0;
            List<String> names = new ArrayList<>();
            for (Path d : testDirs) {
                for (Path f : javaFiles(d)) {
                    String n = d.relativize(f).toString().replace('\\', '/').replace('/', '.');
                    n = n.substring(0, n.length() - ".java".length());
                    if (n.endsWith("Test")) names.add(n);
                }
            }
            names.sort(Comparator.naturalOrder());
            for (String n : names) {
                Class<?> c = cl.loadClass(n);
                List<Method> ms = new ArrayList<>();
                for (Method m : c.getDeclaredMethods()) {
                    if (Modifier.isPublic(m.getModifiers()) && Modifier.isStatic(m.getModifiers())
                            && m.getName().startsWith("test") && m.getParameterCount() == 0) ms.add(m);
                }
                ms.sort(Comparator.comparing(Method::getName));
                for (Method m : ms) {
                    String id = c.getSimpleName() + "." + m.getName();
                    try {
                        m.invoke(null);
                        pass++;
                        System.out.print("PASS " + id + "\n");
                    } catch (InvocationTargetException e) {
                        fail++;
                        Throwable t = e.getCause();
                        System.out.print("FAIL " + id + ": " + t + "\n");
                    }
                }
            }
            System.out.print("\nHasil: " + pass + " lulus, " + fail + " gagal\n");
            System.exit(fail == 0 ? 0 : 1);
        }
    }

    private static List<Path> javaFiles(Path dir) throws Exception {
        if (!Files.exists(dir)) return new ArrayList<>();
        try (Stream<Path> s = Files.walk(dir)) {
            return s.filter(p -> p.toString().endsWith(".java")).sorted().collect(Collectors.toList());
        }
    }
}
