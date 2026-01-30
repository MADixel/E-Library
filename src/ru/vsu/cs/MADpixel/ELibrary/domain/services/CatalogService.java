package ru.vsu.cs.MADpixel.ELibrary.domain.services;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Book;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Genre;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.BookRepository;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Name;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

public class CatalogService {
    private final BookRepository bookRepo;

    public CatalogService(BookRepository bookRepo) {
        this.bookRepo = bookRepo;
    }

    public void addBook (String author, String title, String publisher, String ageLimit, String contentPath, List<Genre> genres) throws SQLException {
        Book book =  new Book(author, title, publisher, ageLimit, contentPath);
        book.setGenres(genres);
        bookRepo.save(book);
    }

    public void updateBook (Book book) throws SQLException {
        bookRepo.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    public void deleteBook (UUID bookId) throws SQLException {
        bookRepo.delete(bookId);
    }
}
