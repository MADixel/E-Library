package ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog;

import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Name;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Book { //Aggregate root

    private UUID bookID;

    private Name author;

    private Name title;

    private Name publisher;

    private List<Genre> genres;

    private AgeLimit ageLimit;
    private String contentPath;

    public Book(String author, String title, String publisher, String ageLimit, String contentPath) {
        this.bookID = UUID.randomUUID();
        this.author = new Name(author);
        this.title = new Name(title);
        this.publisher = new Name(publisher);
        this.ageLimit = new AgeLimit(ageLimit);
        this.contentPath = contentPath;
        this.genres = new ArrayList<>();
    }

    public Book(UUID bookID, String author, String title, String publisher, AgeLimit ageLimit, String contentPath) {
        this.bookID = bookID;
        this.author = new Name(author);
        this.title = new Name(title);
        this.publisher = new Name(publisher);
        this.ageLimit = ageLimit;
        this.contentPath = contentPath;
        this.genres = new ArrayList<>();
    }

    public UUID getBookID() {
        return bookID;
    }

    public String getAuthor() {
        return author.getName();
    }

    public String getTitle() {
        return title.getName();
    }

    public String getPublisher() {
        return publisher.getName();
    }

    public List<Genre> getGenres() {
        return new ArrayList<>(genres);
    }

    public String getContentPath() {
        return contentPath;
    }

    public void addGenre (Genre genre) {
        genres.add(genre);
    }

    public void setGenres (List<Genre> genres) {
        this.genres = genres;
    }

    public AgeLimit getAgeLimit() {
        return ageLimit;
    }

    public void setAgeLimit(AgeLimit ageLimit) {
        this.ageLimit = ageLimit;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(bookID, book.bookID) && Objects.equals(author, book.author) && Objects.equals(title, book.title) && Objects.equals(publisher, book.publisher) && Objects.equals(genres, book.genres);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookID, author, title, publisher, genres);
    }

    @Override
    public String toString() {
        return "ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Book{" +
                "bookID=" + getBookID() +
                ", author=" + getAuthor() +
                ", title=" + getTitle() +
                ", publisher=" + getPublisher() +
                ", genres=" + getGenres().toString() +
                ", ageLimit=" + getAgeLimit() +
                ", contentPath='" + getContentPath() + '\'' +
                '}';
    }

    public void setAuthor(Name author) {
        this.author = author;
    }

    public void setTitle(Name title) {
        this.title = title;
    }

    public void setPublisher(Name publisher) {
        this.publisher = publisher;
    }

    public void setContentPath(String contentPath) {
        this.contentPath = contentPath;
    }
}
