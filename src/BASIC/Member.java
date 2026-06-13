package BASIC;
import java.util.ArrayList;
import java.util.List;
public class Member {
    private String memberId;
    private String name;
    private List<Book>borrowedBooks;

    public Member(String memberId, String name)
    {
        this.memberId = memberId;
        this.name = name;
        borrowedBooks = new ArrayList<>();

    }
    public String getMemberId()
    {
        return memberId;
    }
    public List<Book> getBorrowedBooks()
    {
        return borrowedBooks;
    }
    public boolean canBorrow()
    {
        return borrowedBooks.size()<3;
    }
    public void borrow(Book book) {
        borrowedBooks.add(book);
    }
    public void returnBook(Book book)
    {
        borrowedBooks.remove(book);
    }
}
