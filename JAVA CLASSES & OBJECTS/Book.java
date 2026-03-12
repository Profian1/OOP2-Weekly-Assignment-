// Book.java
public class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isIssued;

    public Book(String title, String author, String isbn) {
        this.title    = title;
        this.author   = author;
        this.isbn     = isbn;
        this.isIssued = false;
    }

    public void issueBook()  { isIssued = true;  System.out.println("\"" + title + "\" has been issued."); }
    public void returnBook() { isIssued = false; System.out.println("\"" + title + "\" has been returned."); }

    public void displayBookInfo() {
        System.out.println("Title  : " + title + " | Author: " + author +
                           " | ISBN: " + isbn + " | Status: " + (isIssued ? "Issued" : "Available"));
    }

    public String getIsbn()      { return isbn; }
    public boolean isIssued()    { return isIssued; }
}