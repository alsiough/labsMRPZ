import java.time.Year;
import java.util.Scanner;

class Bus {
    private String driverName;
    private String busNumber;
    private int routeNumber;
    private String brand;
    private int startYear;
    private int mileage;

    public Bus(String driverName, String busNumber, int routeNumber, String brand, int startYear, int mileage) {
        this.driverName = driverName;
        this.busNumber = busNumber;
        this.routeNumber = routeNumber;
        this.brand = brand;
        this.startYear = startYear;
        this.mileage = mileage;
    }

    public int getRouteNumber() { return routeNumber; }
    public int getStartYear() { return startYear; }
    public int getMileage() { return mileage; }

    public void printRow() {
        System.out.printf("| %-18s | %-12s | %-8d | %-12s | %-4d | %-8d |\n", 
            driverName, busNumber, routeNumber, brand, startYear, mileage);
    }
}

public class lab03 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Bus[] buses = {
            new Bus("Іванов І.І.", "АХ1234ВС", 119, "Богдан", 2010, 150000),
            new Bus("Петров П.П.", "АХ5678ВС", 119, "Еталон", 2018, 80000),
            new Bus("Сидоров С.С.", "АХ9012ВС", 20, "Mercedes", 2008, 320000),
            new Bus("Коваленко К.", "АХ3456ВС", 20, "Богдан", 2020, 45000),
            new Bus("Ткаченко Т.", "АХ7890ВС", 119, "Еталон", 2012, 110000)
        };

        System.out.println(" БАЗА АВТОБУСІВ ");
        printTableHeader();
        for (Bus bus : buses) {
            bus.printRow();
        }
        printTableFooter();


        
        System.out.println("\n--- Завдання 1: Пошук за маршрутом ---");
        int targetRoute = getValidRouteNumber(scanner);
        printBusesByRoute(buses, targetRoute);

        System.out.println("\n--- Завдання 2: Автобуси в експлуатації більше 10 років ---");
        printBusesOlderThan(buses, 10);

        System.out.println("\n--- Завдання 3: Автобуси з пробігом > 100 000 км ---");
        printBusesByMileage(buses, 100000);

        scanner.close();
    }

    //methods

    private static int getValidRouteNumber(Scanner scanner) {
        int routeNumber = 0;
        boolean isValid = false;

        while (!isValid) {
            System.out.print("Введіть номер маршруту для пошуку: ");
            String input = scanner.nextLine();

            try {
                routeNumber = Integer.parseInt(input);
                
                if (routeNumber <= 0) {
                    throw new IllegalArgumentException("Номер маршруту має бути додатним числом.");
                }
                
                isValid = true;
            } catch (NumberFormatException e) {
                System.out.println("-> Помилка типу даних: Введено не ціле число. Спробуйте ще раз.");
            } catch (IllegalArgumentException e) {
                System.out.println("-> Помилка діапазону: " + e.getMessage());
            }
        }
        return routeNumber;
    }

    // task 1
    private static void printBusesByRoute(Bus[] buses, int route) {
        boolean found = false;
        printTableHeader();
        for (Bus bus : buses) {
            if (bus.getRouteNumber() == route) {
                bus.printRow();
                found = true;
            }
        }
        if (!found) {
            System.out.println("| Дані за заданим критерієм відсутні                                            |");
        }
        printTableFooter();
    }

    // task 2
    private static void printBusesOlderThan(Bus[] buses, int yearsLimit) {
        int currentYear = Year.now().getValue(); 
        boolean found = false;
        
        printTableHeader();
        for (Bus bus : buses) {
            int age = currentYear - bus.getStartYear();
            if (age > yearsLimit) {
                bus.printRow();
                found = true;
            }
        }
        if (!found) {
            System.out.println("| Дані за заданим критерієм відсутні                                            |");
        }
        printTableFooter();
    }

    // task 3
    private static void printBusesByMileage(Bus[] buses, int mileageLimit) {
        boolean found = false;
        printTableHeader();
        for (Bus bus : buses) {
            if (bus.getMileage() > mileageLimit) {
                bus.printRow();
                found = true;
            }
        }
        if (!found) {
            System.out.println("| Дані за заданим критерієм відсутні                                            |");
        }
        printTableFooter();
    }

    //additional methods
    private static void printTableHeader() {
        System.out.println("---------------------------------------------------------------------------------");
        System.out.printf("| %-18s | %-12s | %-8s | %-12s | %-4s | %-8s |\n", 
            "ПІБ водія", "Номер авто.", "Маршрут", "Марка", "Рік", "Пробіг");
        System.out.println("---------------------------------------------------------------------------------");
    }

    private static void printTableFooter() {
        System.out.println("---------------------------------------------------------------------------------");
    }
}