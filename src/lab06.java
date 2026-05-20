import java.util.HashSet;
import java.util.Objects;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return Double.compare(point.x, x) == 0 && Double.compare(point.y, y) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return String.format("(%5.1f; %5.1f)", x, y);
    }
}

public class lab06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        Set<Point> points = new HashSet<>();

        System.out.println("=== ГЕНЕРАЦІЯ ТОЧОК ===");
        while (points.size() < 20) {
            double x = Math.round((random.nextDouble() * 100 - 50) * 10.0) / 10.0;
            double y = Math.round((random.nextDouble() * 100 - 50) * 10.0) / 10.0;
            points.add(new Point(x, y));
        }
        System.out.println("Згенеровано 20 точок та додано у HashSet.");

        System.out.println("\n=== ПАРАМЕТРИ ПРЯМОЇ (A*x + B*y + C = 0) ===");
        double A = 0, B = 0, C = 0;
        
        while (true) {
            System.out.print("Введіть коефіцієнт A: ");
            A = scanner.nextDouble();
            System.out.print("Введіть коефіцієнт B: ");
            B = scanner.nextDouble();
            System.out.print("Введіть коефіцієнт C: ");
            C = scanner.nextDouble();

            if (A == 0 && B == 0) {
                System.out.println("Помилка: Коефіцієнти A та B не можуть бути нулями одночасно. Спробуйте ще раз.");
            } else {
                break;
            }
        }

        System.out.println("\n=== ОБЧИСЛЕННЯ ВІДСТАНЕЙ ===");
        
        Point closestPoint = null;
        Point furthestPoint = null;
        double minDistance = Double.MAX_VALUE;
        double maxDistance = Double.MIN_VALUE;

        for (Point p : points) {
            double distance = calculateDistance(p, A, B, C);
            System.out.printf("Точка %s -> Відстань до прямої: %.3f\n", p.toString(), distance);

            if (distance < minDistance) {
                minDistance = distance;
                closestPoint = p;
            }

            if (distance > maxDistance) {
                maxDistance = distance;
                furthestPoint = p;
            }
        }

        System.out.println("\n=== РЕЗУЛЬТАТИ ===");
        System.out.printf("Рівняння прямої: %.1f*x + %.1f*y + %.1f = 0\n", A, B, C);
        
        if (closestPoint != null) {
            System.out.printf("Найближча точка: %s з відстанню %.3f\n", closestPoint, minDistance);
        }
        if (furthestPoint != null) {
            System.out.printf("Найдальша точка: %s з відстанню %.3f\n", furthestPoint, maxDistance);
        }

        scanner.close();
    }

    private static double calculateDistance(Point p, double a, double b, double c) {
        //d = |A*x + B*y + C| / sqrt(A^2 + B^2)
        return Math.abs(a * p.getX() + b * p.getY() + c) / Math.sqrt(a * a + b * b);
    }
}