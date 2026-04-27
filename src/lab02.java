import java.util.Random;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class lab02 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("task 1");
        executeTask1();

        System.out.println("\ntask 2");
        executeTask2(scanner);

        scanner.close();
    }

    //task 1
    private static void executeTask1() {
        Random random = new Random();
        int min = 10000;
        int max = 99999;
        int randomNumber = random.nextInt(max - min + 1) + min;

        String numberStr = String.valueOf(randomNumber);
        System.out.println("Вихідне число: \t" + numberStr);

        String processedStr = processNumberString(numberStr);
        System.out.println("Результат: \t" + processedStr);
        
        //64583 -> 35573
        System.out.println("\nПеревірка прикладу з методички:");
        System.out.println("Вихідне: 64583 -> Результат: " + processNumberString("64583"));
    }

    private static String processNumberString(String str) {
        if (str == null || str.length() < 2) return str;

        char[] chars = str.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            int digit = Character.getNumericValue(chars[i]);
            if (digit % 2 == 0) { // Якщо цифра парна
                if (digit == 0) {
                    chars[i] = '9';
                } else {
                    chars[i] = (char) (chars[i] - 1);
                }
            }
        }

        char temp = chars[0];
        chars[0] = chars[1];
        chars[1] = temp;

        return new String(chars);
    }


    // task 2
    private static void executeTask2(Scanner scanner) {
        String originalText = "Це перший рядок довільного тексту для перевірки.\n" +
                              "А це друге речення! Воно містить різні слова: короткі та довжелезні.\n" +
                              "Програма повинна замінити літеру на заданій позиції.";

        System.out.print("Введіть позицію (k) для заміни букви у словах (наприклад, 3): ");
        int k = scanner.nextInt();

        System.out.print("Введіть символ, на який потрібно замінити: ");
        char replacementChar = scanner.next().charAt(0);

        String modifiedText = processText(originalText, k, replacementChar);

        System.out.println("\n--- ВХІДНІ ПАРАМЕТРИ ---");
        System.out.println("Позиція k: " + k);
        System.out.println("Символ для заміни: '" + replacementChar + "'");

        System.out.println("\n--- ТЕКСТ ДО ОБРОБКИ ---");
        System.out.println(originalText);

        System.out.println("\n--- ТЕКСТ ПІСЛЯ ОБРОБКИ ---");
        System.out.println(modifiedText);
    }

    private static String processText(String text, int k, char replacement) {
        if (k <= 0) {
            System.out.println("Помилка: позиція k має бути більшою за 0.");
            return text;
        }

        StringBuilder resultText = new StringBuilder();
        
        Pattern pattern = Pattern.compile("\\p{L}+");
        Matcher matcher = pattern.matcher(text);
        
        int lastEnd = 0;

        while (matcher.find()) {
            resultText.append(text, lastEnd, matcher.start());
            
            String word = matcher.group();
            
            if (word.length() >= k) {
                String modifiedWord = word.substring(0, k - 1) + replacement + word.substring(k);
                resultText.append(modifiedWord);
            } else {
                resultText.append(word);
            }
            
            lastEnd = matcher.end();
        }
        
        resultText.append(text.substring(lastEnd));

        return resultText.toString();
    }
}