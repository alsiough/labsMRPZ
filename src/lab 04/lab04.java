import java.io.*;
import java.util.Scanner;

public class lab04 {

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        System.out.print("Введіть шлях до вхідного текстового файлу (наприклад, input.txt): ");
        String inputPath = console.nextLine();

        System.out.print("Введіть шлях до результуючого файлу (наприклад, result.txt): ");
        String outputPath = console.nextLine();

        System.out.println("\n--- Розпочато процес обробки ---");

        try (
            BufferedReader reader = new BufferedReader(new FileReader(inputPath));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))
        ) {
            System.out.println("[INFO] Файли успішно відкрито.");
            
            String line;
            int lineCount = 0;

            while ((line = reader.readLine()) != null) {
                lineCount++;
                
                String processedLine = swapFirstAndLastWords(line);
                
                writer.write(processedLine);
                writer.newLine();
                
                System.out.println("[DEBUG] Оброблено рядок " + lineCount);
            }

            System.out.println("[SUCCESS] Обробка завершена. Всього рядків: " + lineCount);
            System.out.println("[INFO] Результат збережено у файл: " + outputPath);

        } catch (FileNotFoundException e) {
            System.err.println("[ERROR] Помилка: Вхідний файл не знайдено за шляхом: " + inputPath);
        } catch (IOException e) {
            System.err.println("[ERROR] Помилка при читанні або записі файлу: " + e.getMessage());
        } finally {
            console.close();
        }
    }


    private static String swapFirstAndLastWords(String line) {
        if (line == null || line.trim().isEmpty()) {
            return line;
        }

        String[] words = line.trim().split("\\s+");

        if (words.length < 2) {
            return line;
        }

        String firstWord = words[0];
        words[0] = words[words.length - 1];
        words[words.length - 1] = firstWord;

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            result.append(words[i]);
            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }
}