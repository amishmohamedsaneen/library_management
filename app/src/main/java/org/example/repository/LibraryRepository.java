package org.example.repository;

import org.example.models.Book;
import org.example.models.BookUnit;
import org.example.models.Lend;
import org.example.models.Patron;

import javax.print.attribute.standard.Copies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibraryRepository {
    public Map<String, Book> books = new HashMap<>();
    public Map<String, Patron> patrons = new HashMap<>();
    public Map<String, BookUnit> bookCopies = new HashMap<>();
    public List<Lend> lends = new ArrayList<>();

    public void printLends() {
        for (Lend lend : lends) {
            lend.PrintLendInfo();
        }
    }
}
