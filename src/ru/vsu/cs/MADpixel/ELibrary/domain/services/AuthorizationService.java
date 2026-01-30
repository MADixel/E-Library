package ru.vsu.cs.MADpixel.ELibrary.domain.services;

import org.mindrot.jbcrypt.BCrypt;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Book;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.reader.Reader;
import ru.vsu.cs.MADpixel.ELibrary.domain.exception.DomainException;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.ReaderRepository;

import java.sql.SQLException;

public class AuthorizationService {
    private final ReaderRepository readerRepo;

    public AuthorizationService(ReaderRepository readerRepo) {
        this.readerRepo = readerRepo;
    }

    public Reader authorise (String login, String password) {
        Reader reader = readerRepo.findByLogin(login);
        if (reader == null) {
            throw new DomainException("Invalid login or password");
        }
        if (!BCrypt.checkpw(password, reader.getHash())) {
            throw new DomainException("Invalid login or password");
        }
        return reader;
    }

    public void update (Reader reader) throws SQLException {
        readerRepo.save(reader);
    }
}
