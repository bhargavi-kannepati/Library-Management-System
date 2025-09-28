import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Book\n2. Add User\n3. Show Books\n4. Show Users\n5. Borrow Book\n6. Return Book\n7. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Book ID: ");
                    String bid = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    lib.addBook(new Book(bid, title, author));
                    break;

                case "2":
                    System.out.print("User ID: ");
                    String uid = sc.nextLine();
                    System.out.print("Name: ");
                    String uname = sc.nextLine();
                    lib.addUser(new User(uid, uname));
                    break;

                case "3":
                    lib.showBooks();
                    break;

                case "4":
                    lib.showUsers();
                    break;

                case "5":
                    System.out.print("Book ID to borrow: ");
                    lib.borrowBook(sc.nextLine());
                    break;

                case "6":
                    System.out.print("Book ID to return: ");
                    lib.returnBook(sc.nextLine());
                    break;

                case "7":
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}