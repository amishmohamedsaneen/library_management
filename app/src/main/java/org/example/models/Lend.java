package org.example.models;

import java.util.Date;

public class Lend {
    private String id;
    private Patron patron;
    private BookUnit bookUnit;
    private Date lendDate;
    private Date returnDate;
    public Lend(String id, Patron patron, BookUnit book, Date lendDate) {
        this.id = id;
        this.patron = patron;
        this.bookUnit = book;
        this.lendDate = lendDate;

    }
    public void returnBook(Date returnDate) {
        this.returnDate = returnDate;
//        notify systems the book is returned
//        make status as available

    }
    public void PrintLendInfo() {
        System.out.println("Lend ID: " + id);
        System.out.println("Patron ID: " + patron.getId());
        System.out.println("BookUnit ID: " + bookUnit.getId());
        System.out.println("Lend Date: " + lendDate.toString());
        if  (returnDate == null) {
            System.out.println("Return Date: " + "--");
        }
        else{
            System.out.println("Return Date: " + returnDate.toString());
        }
    }
    public BookUnit getBookUnit() {
        return bookUnit;
    }
}
