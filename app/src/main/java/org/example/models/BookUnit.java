package org.example.models;

public class BookUnit {
    private String id;
    private Book book;
    private enum LendStatus {
        AVAILABLE, BORROWED
    }
    private LendStatus lendStatus;
    public BookUnit(String id, Book book) {
        this.id = id;
        this.book = book;
        this.lendStatus = LendStatus.AVAILABLE;

    }
    public void markBookAsBorrowed() {
        this.lendStatus = LendStatus.BORROWED;
    }
    public void markBookAsAvailable() {
        this.lendStatus = LendStatus.AVAILABLE;
    }
    public boolean isAvailable(){
        return this.lendStatus == LendStatus.AVAILABLE;
    }
    public String getId() {
        return id;
    }
    public Book getBook() {
        return book;
    }

}
