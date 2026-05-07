import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Searchable {
    void searchByAuthor(String authorName);
}

class ArtExhibition implements Searchable {
    private String location;
    private String time;
    private List<Painting> paintings;

    public ArtExhibition(String location, String time) {
        this.location = location;
        this.time = time;
        this.paintings = new ArrayList<>();
        System.out.println("[INFO] Створено нову виставку за адресою: " + location);
    }

    public void addPainting(String name, String author, String style) {
        Painting newPainting = this.new Painting(name, author, style);
        paintings.add(newPainting);
        System.out.println("[INFO] Додано картину: \"" + name + "\" (Автор: " + author + ")");
    }

    public void displayExhibitionInfo() {
        System.out.println("\n=================================================");
        System.out.println("ХУДОЖНЯ ВИСТАВКА");
        System.out.println("Місце проведення: " + location);
        System.out.println("Час проведення: " + time);
        System.out.println("Експозиція (кількість картин: " + paintings.size() + "):");
        System.out.println("-------------------------------------------------");
        
        if (paintings.isEmpty()) {
            System.out.println("Виставка наразі порожня.");
        } else {
            for (int i = 0; i < paintings.size(); i++) {
                System.out.print((i + 1) + ". ");
                paintings.get(i).printInfo();
            }
        }
        System.out.println("=================================================\n");
    }

    @Override
    public void searchByAuthor(String authorName) {
        System.out.println("[ПОШУК] Шукаємо картини автора: " + authorName + "...");
        boolean found = false;
        
        for (Painting painting : paintings) {
            if (painting.getAuthor().equalsIgnoreCase(authorName)) {
                System.out.print(" -> Знайдено: ");
                painting.printInfo();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println(" -> Картин даного автора не знайдено на цій виставці.");
        }
    }

    class Painting {
        private String name;
        private String author;
        private String style;

        public Painting(String name, String author, String style) {
            this.name = name;
            this.author = author;
            this.style = style;
        }

        public String getAuthor() {
            return author;
        }

        public void printInfo() {
            System.out.printf("Назва: \"%-15s\" | Автор: %-15s | Направлення: %s\n", 
                              name, author, style);
        }
    }
}

public class lab05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- НАЛАШТУВАННЯ ВИСТАВКИ ---");
        System.out.print("Введіть місце проведення виставки: ");
        String location = scanner.nextLine();
        
        System.out.print("Введіть час проведення (наприклад, '10:00 - 18:00'): ");
        String time = scanner.nextLine();

        ArtExhibition exhibition = new ArtExhibition(location, time);

        System.out.println("\n--- ДОДАВАННЯ КАРТИН ---");
        boolean addMore = true;
        while (addMore) {
            System.out.print("Введіть назву картини: ");
            String name = scanner.nextLine();
            
            System.out.print("Введіть автора картини: ");
            String author = scanner.nextLine();
            
            System.out.print("Введіть художнє направлення (наприклад, Кубізм, Реалізм): ");
            String style = scanner.nextLine();

            exhibition.addPainting(name, author, style);

            System.out.print("\nДодати ще одну картину? (т/н): ");
            String response = scanner.nextLine();
            if (response.equalsIgnoreCase("н") || response.equalsIgnoreCase("n") || response.equalsIgnoreCase("ні")) {
                addMore = false;
            }
            System.out.println();
        }

        exhibition.displayExhibitionInfo();

        System.out.println("--- ПОШУК ІНФОРМАЦІЇ ---");
        System.out.print("Введіть ім'я автора для пошуку його картин: ");
        String searchAuthor = scanner.nextLine();
        
        Searchable searchableExhibition = exhibition;
        searchableExhibition.searchByAuthor(searchAuthor);

        System.out.println("\n[INFO] Програму завершено.");
        scanner.close();
    }
}