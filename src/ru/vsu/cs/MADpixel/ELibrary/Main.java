package ru.vsu.cs.MADpixel.ELibrary;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Book;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Genre;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.reader.Reader;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.BookRepository;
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
//        There is some test inserts in db
        JDBCBookRepository bookRepo = new JDBCBookRepository();
        JDBCReaderRepository readerRepo = new JDBCReaderRepository();

//        Book book = new Book("A. Puskin", "Ruslan and Ludmila", "Mosizdat", "3+", "");
//        book.addGenre(new Genre("Poem"));
//        book.addGenre(new Genre("Fairy tale"));
//        bookRepo.save(book);

        Reader reader = new Reader("Nekonya", "John", "Sebastian", "Smith", "nekonya@mail.com");
        reader.addBookmark(new Bookmark(100, bookRepo.findByTitle(new Name("Ruslan and Ludmila")).getFirst().getBookID()));
        readerRepo.save(reader);

//        Search operations for ensure that inserts were executed
        System.out.println(readerRepo.findByLogin("Nekonya").toString());
        System.out.println(bookRepo.findByTitle(new Name("Ruslan and Ludmila")).toString());
    }
}