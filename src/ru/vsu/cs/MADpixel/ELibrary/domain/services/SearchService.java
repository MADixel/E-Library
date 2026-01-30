package ru.vsu.cs.MADpixel.ELibrary.domain.services;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Book;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.BookRepository;

import java.util.List;

public class SearchService {
    private final BookRepository repo;

    public SearchService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> search (String value) {
        return repo.findByAuthorOrTitle(value);
    }
}
