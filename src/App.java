import java.util.Scanner;
import java.util.Random;

public class App {
    public static void main(String[] args) {
        System.out.println("Розробник: Сергієнко О.М.");
        System.out.println("Лабораторна робота №1. Варіант №11");

        int[][] A = new int[3][3];
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                A[i][j] = random.nextInt(100); 
            }
        }

        System.out.println("\n--- Матриця А ---");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(A[i][j] + "\t"); 
            }
            System.out.println();
        }

        System.out.println("\n--- Обробка матриці ---");
        System.out.print("Введіть номер рядка i (від 0 до 2): ");
        int i = scanner.nextInt();
        
        System.out.print("Введіть номер стовпця j (від 0 до 2): ");
        int j = scanner.nextInt();

        if (i >= 0 && i < 3 && j >= 0 && j < 3) {
            System.out.println("\nРезультат:");
            System.out.println("Значення a[" + i + "][" + j + "] матриці А дорівнює: " + A[i][j]);
        } else {
            System.out.println("\nПомилка: індекси виходять за допустимі межі матриці (потрібно від 0 до 2).");
        }

        scanner.close();
    }
}