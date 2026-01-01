import java.io.*;
import java.util.*;

public class BookStore {

    // Linked List
    private BookNode head;
    private int totalBooks;

    // Stack (Undo)
    private BookStack undoStack;

    // Queue (Issue Book)
    private BookNode[] issueQueue;
    private int front, rear, capacity;

    // File
    private final String FILE = "library.txt";

    // ================= CONSTRUCTOR =================
    public BookStore() {
        head = null;
        totalBooks = 0;

        undoStack = new BookStack(50);

        capacity = 10;
        issueQueue = new BookNode[capacity];
        front = rear = -1;

        loadFromFile();
    }

    // ================= FILE HANDLING =================
    private void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            BookNode t = head;
            while (t != null) {
                bw.write(t.id + "," + t.title + "," + t.author + "," +
                        t.issued + "," + t.issuedTo);
                bw.newLine();
                t = t.next;
            }
        } catch (Exception e) {
            System.out.println("File Save Error!!");
        }
    }

    private void loadFromFile() {
        File f = new File(FILE);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                BookNode b = new BookNode();
                b.id = Integer.parseInt(d[0]);
                b.title = d[1];
                b.author = d[2];
                b.issued = Boolean.parseBoolean(d[3]);
                b.issuedTo = d[4];
                b.next = head;
                head = b;
                totalBooks++;
            }
        } catch (Exception e) {
            System.out.println("File Load Error!!");
        }
    }

    // ================= ADD BOOK =================
    public void addBook() {
        Scanner sc = new Scanner(System.in);
        BookNode b = new BookNode();

        System.out.print("Book ID: ");
        b.id = sc.nextInt();
        sc.nextLine();

        System.out.print("Title: ");
        b.title = sc.nextLine();

        System.out.print("Author: ");
        b.author = sc.nextLine();

        b.issued = false;
        b.issuedTo = "";

        b.next = head;
        head = b;
        totalBooks++;

        saveToFile();
        System.out.println("[✔] Book has been successfully added to the library.");

    }

    // ================= INSERTION SORT =================
    private void insertionSort(BookNode[] arr) {
        for (int i = 1; i < arr.length; i++) {
            BookNode key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].id > key.id) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // ================= BINARY SEARCH =================
    private BookNode binarySearch(BookNode[] arr, int id) {
        int l = 0, r = arr.length - 1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (arr[m].id == id) return arr[m];
            if (arr[m].id < id) l = m + 1;
            else r = m - 1;
        }
        return null;
    }

    // ================= SEARCH =================
    public void searchBook() {
        if (totalBooks == 0) {
            System.out.println("No books available!!");
            return;
        }

        BookNode[] arr = new BookNode[totalBooks];
        BookNode t = head;
        int i = 0;

        while (t != null) {
            arr[i++] = t;
            t = t.next;
        }

        insertionSort(arr);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        BookNode b = binarySearch(arr, id);
        if (b != null)
            System.out.println("Success!! Found: " + b.title + " by " + b.author);
        else
            System.out.println("Book Not Found!!");
    }

    // ================= ISSUE BOOK (QUEUE) =================
    public void issueBook() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Student Name: ");
        String name = sc.nextLine();

        BookNode t = head;
        while (t != null) {
            if (t.id == id && !t.issued) {

                if ((rear + 1) % capacity == front) {
                    System.out.println("Issue Queue Full!!");
                    return;
                }

                if (front == -1) front = 0;
                rear = (rear + 1) % capacity;
                issueQueue[rear] = t;

                t.issued = true;
                t.issuedTo = name;

                saveToFile();
                System.out.println("Book Issued!");
                return;
            }
            t = t.next;
        }
        System.out.println("Book Not Available!");
    }

    // ================= DELETE + UNDO =================
    public void deleteBook() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Book ID: ");
        int id = sc.nextInt();

        BookNode t = head, p = null;

        while (t != null) {
            if (t.id == id) {
                undoStack.push(t);
                if (p == null) head = t.next;
                else p.next = t.next;

                totalBooks--;
                saveToFile();
                System.out.println("Book Deleted (Undo Available)!");
                return;
            }
            p = t;
            t = t.next;
        }
        System.out.println("Book Not Found!!");
    }

    public void undoDelete() {
        BookNode b = undoStack.pop();
        if (b != null) {
            b.next = head;
            head = b;
            totalBooks++;
            saveToFile();
            System.out.println("Undo Successful!");
        } else {
            System.out.println("Nothing to Undo!");
        }
    }

    // ================= LIST =================
    public void listBooks() {
        BookNode t = head;
        while (t != null) {
            System.out.println(
                    "ID: " + t.id + " | " +
                            "Title: " + t.title + " | " +
                            "Author: " + t.author + " | " +
                            "Status: " + (t.issued ? "Issued!!" : "Available!!")
            );

            t = t.next;
        }
    }
}