package org.example;

public class Book {
    private int bookId;
    private String bookName;
    private String Author;
    private Boolean isIssued;
    private String bookType;

    public Book(int bookId, String bookName, String author, String bookType) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.Author = author;
        this.isIssued = false;
        this.bookType = bookType;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return Author;
    }

    public void setAuthor(String author) {
        Author = author;
    }

    public Boolean getIssued() {
        return isIssued;
    }

    public void setIssued(Boolean issued) {
        isIssued = issued;
    }

    public String getBookType() {
        return bookType;
    }

    public void setBookType(String bookType) {
        this.bookType = bookType;
    }

    public void displayBookInfo() {
        System.out.println("Book ID : " + bookId);
        System.out.println("Title : " + bookName);
        System.out.println("Author : " + Author);
        System.out.println("Status : " + (isIssued ? "Issued" : "Available"));
        System.out.println("BookType : " + bookType);
    }
}