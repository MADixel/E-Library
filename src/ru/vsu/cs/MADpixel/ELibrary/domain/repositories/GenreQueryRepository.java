package ru.vsu.cs.MADpixel.ELibrary.domain.repositories;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Genre;

import java.util.List;

public interface GenreQueryRepository {
    public List<Genre> getGenres();
}
