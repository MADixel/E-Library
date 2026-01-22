package ru.vsu.cs.MADpixel.ELibrary.domain.repositories;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface Repository<T> {
    void delete (UUID id) throws SQLException;
    void save (T entity) throws SQLException;

}
