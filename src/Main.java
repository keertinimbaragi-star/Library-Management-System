package library;
import java.util.*;
class Main {
    static class Book {
        int id;
        String title, author;
        boolean issued = false;

        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
        }
    }
    static class Member {
        int id, count = 0;
        String name;
        Member(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }
    @SuppressWarnings("serial")
    static class IssueLimitException extends Exception {
        IssueLimitException(String msg) {
            super(msg);
        }
    }
    static ArrayList<Book> books = new ArrayList<>();
    static ArrayList<Member> members = new ArrayList<>();
    static ArrayList<String> transactions = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static Book findBook(int id) {
        for (Book b : books)
            if (b.id == id) return b;
        return null;
    }
    static Member findMember(int id) {
        for (Member m : members)
            if (m.id == id) return m;
        return null;
    }
    static void displayBooks() {
        for (Book b : books)
            System.out.println(b.id + " | " + b.title + " | "
                    + b.author + " | "
                    + (b.issued ? "Issued" : "Available"));
    }
    static void searchBook() {
        System.out.print("Enter title or author: ");
        String key = sc.nextLine().toLowerCase();

        boolean found = false;

        for (Book b : books) {
            if (b.title.toLowerCase().contains(key) ||
                b.author.toLowerCase().contains(key)) {

                System.out.println(b.id + " | " + b.title
                        + " | " + b.author);
                found = true;
            }
        }
        if (!found)
            System.out.println("Book not found!");
    }
    static void issueBook() throws IssueLimitException {
        System.out.print("Enter Book ID: ");
        Book b = findBook(Integer.parseInt(sc.nextLine()));

        System.out.print("Enter Member ID: ");
        Member m = findMember(Integer.parseInt(sc.nextLine()));

        if (b == null || m == null) {
            System.out.println("Invalid Book or Member ID!");
            return;
        }
        if (m.count >= 2)
            throw new IssueLimitException("Maximum issue limit reached!");
        if (b.issued) {
            System.out.println("Book already issued!");
            return;
        }
        b.issued = true;
        m.count++;
        transactions.add(m.name + " issued " + b.title);
        System.out.println("Book issued successfully!");
    }
    static void returnBook() {
        System.out.print("Enter Book ID: ");
        Book b = findBook(Integer.parseInt(sc.nextLine()));
        System.out.print("Enter Member ID: ");
        Member m = findMember(Integer.parseInt(sc.nextLine()));
        if (b == null || m == null) {
            System.out.println("Invalid Book or Member ID!");
            return;
        }
        if (!b.issued || m.count == 0) {
            System.out.println("Invalid return!");
            return;
        }
        b.issued = false;
        m.count--;
        transactions.add(m.name + " returned " + b.title);
        System.out.println("Book returned successfully!");
    }
    static void displayMembers() {
        for (Member m : members)
            System.out.println(m.id + " | " + m.name
                    + " | Books issued: " + m.count);
    }
    static void report() {
        System.out.println("\nTransaction Report");
        for (String t : transactions)
            System.out.println(t);
    }
    static void issuedBooks() {
        System.out.println("\nIssued Books:");
        for (Book b : books)
            if (b.issued)
                System.out.println(b.id + " | " + b.title);
    }
    public static void main(String[] args) {
        books.add(new Book(101, "Java Programming", "James Gosling"));
        books.add(new Book(102, "Python Basics", "Guido van Rossum"));
        books.add(new Book(103, "C Programming", "Dennis Ritchie"));
        books.add(new Book(104, "Data Structures", "Mark Allen"));
        members.add(new Member(1, "Keerti"));
        members.add(new Member(2, "Nayana"));
        int choice;
        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Display Books");
            System.out.println("2. Search Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display Members");
            System.out.println("6. Exit");
            System.out.println("7. Transaction Report");
            System.out.println("8. Issued Books");
            System.out.print("Enter choice: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1: displayBooks(); break;
                    case 2: searchBook(); break;
                    case 3:
                        try {
                            issueBook();
                        } catch (IssueLimitException e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 4: returnBook(); break;
                    case 5: displayMembers(); break;
                    case 6: System.out.println("Thank you!"); break;
                    case 7: report(); break;
                    case 8: issuedBooks(); break;
                    default: System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
            }

        } while (choice != 6);
    }
}
