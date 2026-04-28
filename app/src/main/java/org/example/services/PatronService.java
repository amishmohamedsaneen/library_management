package org.example.services;

import org.example.repository.LibraryRepository;
import org.example.models.Lend;
import org.example.models.Patron;

import java.util.List;

public class PatronService {
    private LibraryRepository repo;
    public PatronService(LibraryRepository repo) {
        this.repo = repo;
    }
    public void addPatron(String id, String name) {
        Patron patron = new Patron(id, name);
        repo.patrons.put(patron.getId(), patron);
    }
//    public Patron getPatron(String id) {
//        Patron patron = repo.patrons.get(id);
//        return patron;
//    }
    public void updatePatron(String id, String name) {
        Patron patron = repo.patrons.get(id);
        patron.setName(name);
    }


    public List<Lend> getPatronBrowsingHistroy(String id) {
        Patron patron = repo.patrons.get(id);
        return patron.getLends();
    }
}
