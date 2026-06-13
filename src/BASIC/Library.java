package BASIC;

import java.util.*;

class Library {

    private Map<String, Book> books;

    public Library() {
        books = new HashMap<>();
    }

    // Add Book
    public void addBook(Book book) {

        if (books.containsKey(book.getIsbn())) {
            System.out.println("ISBN already exists!");
            return;
        }

        books.put(book.getIsbn(), book);
    }

    // Search By Title
    public List<Book> searchByTitle(String title) {

        List<Book> result = new ArrayList<>();

        for (Book book : books.values()) {
            if (book.getTitle()
                    .toLowerCase()
                    .contains(title.toLowerCase())) {
                result.add(book);
            }
        }

        return result;
    }

    // Search By Author
    public List<Book> searchByAuthor(String author) {

        List<Book> result = new ArrayList<>();

        for (Book book : books.values()) {
            if (book.getAuthor()
                    .toLowerCase()
                    .contains(author.toLowerCase())) {
                result.add(book);
            }
        }

        return result;
    }

    // Borrow Book
    public void borrowBook(String isbn, Member member) {

        Book book = books.get(isbn);

        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book already borrowed");
            return;
        }

        if (!member.canBorrow()) {
            System.out.println(
                    "Member reached limit (3 books)"
            );
            return;
        }

        book.borrowBook();
        member.borrow(book);

        System.out.println(
                "Borrowed successfully. Due Date: "
                        + book.getDueDate()
        );
    }

    // Return Book
    public void returnBook(String isbn, Member member) {

        Book book = books.get(isbn);

        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        book.returnBook();
        member.returnBook(book);

        System.out.println("Book returned");
    }
}