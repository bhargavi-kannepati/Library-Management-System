import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added.");
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User added.");
    }

    public void showBooks() {
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public void showUsers() {
        for (User u : users) {
            System.out.println(u);
        }
    }

    public void borrowBook(String bookId) {
        for (Book b : books) {
            if (b.getId().equals(bookId)) {
                if (b.isAvailable()) {
                    b.borrow();
                    System.out.println("Book borrowed.");
                } else {
                    System.out.println("Book is already borrowed.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(String bookId) {
        for (Book b : books) {
            if (b.getId().equals(bookId)) {
                b.returnBook();
                System.out.println("Book returned.");
                return;
            }
        }
        System.out.println("Book not found.");
    }
}