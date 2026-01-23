package ru.vsu.cs.MADpixel.ELibrary.domain.repositories;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.AgeLimit;

import java.util.List;

public interface AgeLimitQueryRepository{
    List<AgeLimit> getAgeLimit();
}
