package ru.vsu.cs.MADpixel.ELibrary;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Book;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Genre;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.reader.Reader;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.BookRepository;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.ReaderRepository;
import ru.vsu.cs.MADpixel.ELibrary.domain.services.*;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Bookmark;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Mail;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Name;
import ru.vsu.cs.MADpixel.ELibrary.infrastructure.persistence.jdbc.JDBCBookRepository;
import ru.vsu.cs.MADpixel.ELibrary.infrastructure.persistence.jdbc.JDBCReaderRepository;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static ru.vsu.cs.MADpixel.ELibrary.infrastructure.persistence.jdbc.DatabaseConnection.getConnection;

public class Main {
    public static void main(String[] args) throws Exception {
        BookRepository bookRepository = new JDBCBookRepository();
        ReaderRepository readerRepository = new JDBCReaderRepository();
        CatalogService catalogService = new CatalogService(bookRepository);

        List<Genre> genres = new ArrayList<>();
        genres.add(new Genre("Poem"));
        genres.add(new Genre("Fairy tale"));
        catalogService.addBook("A. Puskin", "Ruslan and Ludmila", "Mosizdat", "3+", "", genres);
        genres.clear();

        genres.add(new Genre("Novel"));
        catalogService.addBook("M. Lermontov", "Hero of Our Time", "Mosizdat", "12+", "", genres);

        System.out.println(catalogService.getAllBooks().toString());

        SearchService searchService = new SearchService(bookRepository);

        Book book = searchService.search("Ruslan and Ludmila").getFirst();
        book.addGenre(new Genre("Romantic"));
        book.setPublisher(new Name("PiterIzdat"));
        catalogService.updateBook(book);

        RegistrationService registrationService = new RegistrationService(readerRepository);

        registrationService.register("nekonya", "Константин", "Валерьевич", "Лебеда", "nekonya@mail.com", "12345678");

        AuthorizationService authorizationService = new AuthorizationService(readerRepository);

        Reader reader = authorizationService.authorise("nekonya", "12345678");

        BookmarkService bookmarkService = new BookmarkService();

        bookmarkService.addOrUpdateBookmark(new Bookmark(45, book.getBookID()), reader);

        System.out.println(reader.getBookmarks().toString());

        authorizationService.update(reader);

    }
}