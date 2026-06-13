package BASIC;

import java.time.LocalDate;

public class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean available ;
    private LocalDate dueDate;

    public Book(String isbn,String title ,String author)
    {
        this.isbn = isbn;
        this.title =title;
        this.author =author;
        this.available = true;
        this.dueDate =  null;
    }
    public String getIsbn()
    {
        return isbn;
    }
    public String getTitle()
    {
        return title;
    }
    public String getAuthor()
    {
        return author;
    }
    public boolean isAvailable()
    {
        return  available;
    }
    public LocalDate getDueDate()
    {
        return dueDate;
    }
    public void borrowBook()
    {
        available = false;
        dueDate = LocalDate.now().plusDays(14);
    }
    public void  returnBook()
    {
        available = true;
        dueDate = null;
    }

    @Override
    public String toString()
    {
        return "ISBN:"+isbn+",Title:"+title+",Author:"+author+",Available:"+available+",Due Date"+dueDate;
    }
}
