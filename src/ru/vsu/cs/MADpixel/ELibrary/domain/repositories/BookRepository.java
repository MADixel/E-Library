package ru.vsu.cs.MADpixel.ELibrary.domain.repositories;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.AgeLimit;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Book;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Genre;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Name;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookRepository extends Repository<Book> {
    Book findByKey (UUID id);
    List<Book> findByAuthor (Name author);
    List<Book> findByTitle (Name title);
    List<Book> findByPublisher (Name publisher);
    List<Book> findByGenre (String genre);
    List<Book> findByAgeLimit (AgeLimit ageLimit);
    List<Book> findByAuthorOrTitle (String value);
    List<Book> findAll();
}
