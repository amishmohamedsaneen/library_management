package org.example.services;

import org.example.repository.LibraryRepository;
import org.example.models.Book;
import org.example.models.BookUnit;
import org.example.models.Lend;
import org.example.models.Patron;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public class LendingService {
    private LibraryRepository libRepo;
    public LendingService(LibraryRepository libRepo) {
        this.libRepo = libRepo;
    }
//    implement lending (checkout), returning
//    patron is expected to have exact book ie bookcopy id to lend the book. this simulates an offline library functionality.
    public Lend lendBookCopy( String patronId, String bookUnitId){
        BookUnit bookCopy = libRepo.bookCopies.get(bookUnitId);

        Patron patron = libRepo.patrons.get(patronId);
        if (patron == null || bookCopy == null){return null;}
        String lendId = UUID.randomUUID().toString();
        Lend newLend = new Lend(lendId, patron, bookCopy, new Date());

        bookCopy.markBookAsBorrowed();
        patron.addLend(newLend);
        libRepo.lends.add(newLend);
        return newLend;
    }
    public Lend lendBook(String patronId, String bookId){
        Book book = libRepo.books.get(bookId);
        Patron patron = libRepo.patrons.get(patronId);
        if (patron == null || book == null){return null;}
//        get available book copy from books
        BookUnit copy = book.getAvailableCopy();
        if  (copy == null){return null;}
        String lendId = UUID.randomUUID().toString();
        Lend newLend = new Lend(lendId, patron, copy, new Date());
        this.libRepo.lends.add(newLend);
        return newLend;
    }

    public boolean returnBook(String bookUnitId){
        List<Lend> lends = libRepo.lends;

        for (Lend lend : lends){
            System.out.println();
            lend.PrintLendInfo();
            if (lend.getBookUnit().getId() != bookUnitId){
                System.out.println("Book Unit Id: " + lend.getBookUnit().getId()+"not the required Book Unit");
                continue;
            }
            System.out.println("Book Unit Id: " + lend.getBookUnit().getId()+" this required Book Unit");
            lend.returnBook(new Date());
            return true;
        }
        return false;

    }
}
