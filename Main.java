import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BookStore bookStore = new BookStore();
        Scanner scanner = new Scanner(System.in);
        System.out.println(
                "\n====================================================" +
                "\n               LIBRARY MANAGEMENT SYSTEM            " +
                "\n===================================================="
        );


        while (true) {
            System.out.println(
                    "\n---------------------- MENU ----------------------" +
                            "\n 1. Add Book" +
                            "\n 2. Search Book" +
                            "\n 3. Issue Book" +
                            "\n 4. Delete Book" +
                            "\n 5. Undo Delete" +
                            "\n 6. List Books" +
                            "\n 7. Exit" +
                            "\n--------------------------------------------------"
            );
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> bookStore.addBook();
                case 2 -> bookStore.searchBook();
                case 3 -> bookStore.issueBook();
                case 4 -> bookStore.deleteBook();
                case 5 -> bookStore.undoDelete();
                case 6 -> bookStore.listBooks();
                case 7 -> {
                    System.out.println("Exiting System...");
                    return;
                }
                default -> System.out.println("Invalid Choice");
            }
        }
    }
}
