package ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog;

import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Name;

import java.util.Objects;
import java.util.UUID;

public class Genre {
    private UUID genreId;

    private Name genreName;

    public Genre(String genreName) {
        this.genreId = UUID.randomUUID();
        this.genreName = new Name(genreName);
    }

    public Genre(UUID genreId, String genreName) {
        this.genreId = genreId;
        this.genreName = new Name(genreName);
    }

    public UUID getGenreId() {
        return genreId;
    }

    public void setGenreId(String id) {
        this.genreId = UUID.fromString(id);
    }

    public void setGenreName(Name genreName) {
        this.genreName = genreName;
    }

    public String getGenreName() {
        return genreName.getName();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Genre genre = (Genre) o;
        return Objects.equals(genreId, genre.genreId) && Objects.equals(genreName, genre.genreName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(genreId, genreName);
    }

    @Override
    public String toString() {
        return "ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Genre{" +
                "genreId=" + getGenreId() +
                ", genreName=" + getGenreName() +
                '}';
    }
}
