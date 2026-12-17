package org.example;
import java.util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    static void main() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addItem();
                case 2 -> addMember();
                case 3 -> borrowItem();
                case 4 -> returnItem();
                case 5 -> library.listCatalog();
                case 6 -> library.printReport();
                case 7 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                case 8 -> library.searchByTitle(readText("Title keyword: "));
                case 9 -> library.listAvailable();
                default -> System.out.println("Invalid choice, please pick a number from the menu.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== Library Lending System =====");
        System.out.println("1. Add Item");
        System.out.println("2. Add Member");
        System.out.println("3. Borrow Item");
        System.out.println("4. Return Item");
        System.out.println("5. List Catalog");
        System.out.println("6. Report");
        System.out.println("7. Exit");
        System.out.println("8. Search by Title (bonus)");
        System.out.println("9. Show Available Items (bonus)");
    }

    // ---------- menu actions ----------
    private static void addItem() {
        System.out.println("Kind: 1) Book  2) Magazine  3) DVD");
        int kind = readInt("Choose kind: ");
        try {
            LibraryItem item;
            switch (kind) {
                case 1 -> {
                    String title = readText("Title: ");
                    String author = readText("Author: ");
                    int pages = readInt("Pages: ");
                    item = new Book(title, author, pages);
                }
                case 2 -> {
                    String title = readText("Title: ");
                    int issue = readInt("Issue number: ");
                    item = new Magazine(title, issue);
                }
                case 3 -> {
                    String title = readText("Title: ");
                    int runtime = readInt("Runtime (minutes): ");
                    item = new DVD(title, runtime);
                }
                default -> {
                    System.out.println("Invalid kind.");
                    return;
                }
            }
            library.addItem(item);
            System.out.println("Added " + item.getId() + ".");
        } catch (IllegalArgumentException e) {
            System.out.println("Could not add item: " + e.getMessage());
        }
    }

    private static void addMember() {
        String id = readText("Member id: ");
        String name = readText("Name: ");
        int max = readInt("Max items allowed: ");
        try {
            library.addMember(new Member(id, name, max));
            System.out.println("Added member " + id + ".");
        } catch (IllegalArgumentException | LibraryException e) {
            System.out.println("Could not add member: " + e.getMessage());
        }
    }

    private static void borrowItem() {
        String memberId = readText("Member id: ");
        String itemId = readText("Item id: ");
        try {
            library.borrowItem(memberId, itemId);
            System.out.println("Borrowed " + itemId + " to " + memberId + ".");
        } catch (LibraryException e) {
            System.out.println("Could not borrow: " + e.getMessage() + ".");
        }
    }

    private static void returnItem() {
        String memberId = readText("Member id: ");
        String itemId = readText("Item id: ");
        try {
            library.returnItem(memberId, itemId);
            System.out.println("Returned " + itemId + " from " + memberId + ".");
        } catch (LibraryException e) {
            System.out.println("Could not return: " + e.getMessage() + ".");
        }
    }

    // ---------- safe input helpers ----------
    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }

        }
    }
}
