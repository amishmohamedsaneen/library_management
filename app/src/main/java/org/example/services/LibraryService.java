package org.example.services;

import org.example.repository.LibraryRepository;
import org.example.models.Book;
import org.example.models.BookUnit;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class LibraryService {
    private LibraryRepository libRepo;
    public LibraryService(LibraryRepository libRepo) {
        this.libRepo = libRepo;
    }
    public void addBook(String id, String title, String author, String ISBN, int copiesCount){

        Book book = new Book(id, title, author, ISBN);
        List<BookUnit> copyList = new ArrayList();
        for (int i = 0; i < copiesCount; i++){
            String copyId = UUID.randomUUID().toString();
            BookUnit newCopy = new BookUnit(copyId, book);
            libRepo.bookCopies.put(copyId, newCopy);
            copyList.add(newCopy);
        }
        book.setCopies(copyList);
        libRepo.books.put(book.getId(), book);
    }

    public Book getBook(String id){
        Book book = libRepo.books.get(id);
        return book;
    }
    public void printBook(String id){
        Book book = libRepo.books.get(id);
        book.PrintBook();
    }
    public void addbookCopy(String id, int copyCount){
        Book book = libRepo.books.get(id);
        for (int i = 0; i < copyCount; i++){
            String copyId = UUID.randomUUID().toString();
            BookUnit newCopy = new BookUnit(copyId, book);
            libRepo.bookCopies.put(copyId, newCopy);
            book.addCopy(newCopy);
        }
    }
    public void removeBook(String id){
        Book book = libRepo.books.get(id);
        libRepo.books.remove(book.getId());
    }
    public void removeBookCopy(String id){
        Book book = libRepo.books.get(id);
        libRepo.bookCopies.remove(book.getId());
    }

}
