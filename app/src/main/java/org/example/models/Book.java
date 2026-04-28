package org.example.models;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Book {
    private String id;
    private String title;
    private String author;
    private String ISBN;
    private List<BookUnit> Copies =  new ArrayList();
    public Book(String id, String title, String author, String ISBN) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;

    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getISBN() {
        return ISBN;
    }
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }
    public List<BookUnit> getCopies() {
        return Copies;
    }
    public void setCopies(List<BookUnit> copies) {
        Copies = copies;
    }
    public void addCopy(BookUnit copy) {
        Copies.add(copy);
    }
    public void PrintBook(){
        System.out.println("Book ID: " + id);
        System.out.println("Book Title: " + title);
        System.out.println("Book Author: " + author);
        System.out.println("Book ISBN: " + ISBN);
        System.out.println("Book Copy Count: " + Copies.size());
    }

    public BookUnit getAvailableCopy(){
        for  (BookUnit copy : Copies){
            if (copy.isAvailable()){return copy;}
        }
        return null;
    }

}
