import controller.SpreadsheetController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SpreadsheetController controller = new SpreadsheetController();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nSpreadsheet Content Manager---");
            System.out.println("1. Set cell content");
            System.out.println("2. View cell content");
            System.out.println("3. Save spreadsheet (.s2v)");
            System.out.println("4. Load spreadsheet (.s2v)");
            System.out.println("5. Exit");
            System.out.print("Select option: ");

            String option = scanner.nextLine().trim();
            try {
                switch (option) {
                    case "1" -> {
                        System.out.print("Enter coordinate (e.g., A1): ");
                        String coord = scanner.nextLine().trim();
                        System.out.print("Enter content (number, text, or =formula): ");
                        String content = scanner.nextLine();
                        controller.setCell(coord, content);
                        System.out.println("Cell " + coord.toUpperCase() + " updated.");
                    }
                    case "2" -> {
                        System.out.print("Enter coordinate (e.g., A1): ");
                        String coord = scanner.nextLine().trim();
                        System.out.println("Content at " + coord.toUpperCase() + ": " + controller.getCellContentString(coord));
                    }
                    case "3" -> {
                        System.out.print("Enter file path to save (e.g., test.s2v): ");
                        String path = scanner.nextLine().trim();
                        controller.saveSpreadsheet(path);
                        System.out.println("Saved successfully to " + path);
                    }
                    case "4" -> {
                        System.out.print("Enter file path to load (e.g., test.s2v): ");
                        String path = scanner.nextLine().trim();
                        controller.loadSpreadsheet(path);
                        System.out.println("Loaded successfully from " + path);
                    }
                    case "5" -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}