import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** Лабораторна робота №5.*/
public class Main5 {
    public static void main(String[] args) throws IOException {
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        PrintWriter out = new PrintWriter(new BufferedWriter(
                new OutputStreamWriter(System.out, StandardCharsets.UTF_8)), true);

        File file;
        while (true) {
            out.print("Введіть назву файлу з англійським текстом: ");
            out.flush();
            String path = console.readLine();
            if (path == null) return;
            file = new File(path.trim());
            if (file.isFile()) break;
            out.println("Файл не знайдено. Спробуйте ще раз.");
        }

        HashSet<String> words = new HashSet<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                for (String w : line.toLowerCase().split("[^a-z']+")) {
                    w = w.replaceAll("^'+|'+$", "");   
                    if (!w.isEmpty()) words.add(w);   
                }
            }
        } catch (IOException ex) {
            out.println("Помилка читання файлу: " + ex.getMessage());
            return;
        }

        ArrayList<String> sorted = new ArrayList<>(words);
        Collections.sort(sorted);

        out.println("Кількість різних слів: " + words.size());
        out.println("Різні слова:");
        for (String w : sorted) out.println("  " + w);
    }
}
