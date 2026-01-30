package ru.vsu.cs.MADpixel.ELibrary.domain.services;


import org.mindrot.jbcrypt.BCrypt;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.reader.Reader;
import ru.vsu.cs.MADpixel.ELibrary.domain.exception.DomainException;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.ReaderRepository;
import ru.vsu.cs.MADpixel.ELibrary.infrastructure.persistence.jdbc.JDBCReaderRepository;

public class RegistrationService {
    private final ReaderRepository repo;

    public RegistrationService (ReaderRepository repo) {
        this.repo = repo;
    }

    public void register (String login, String firstName, String secondName, String thirdName, String eMail, String password) throws Exception {
        if (repo.findByLogin(login) != null) {
            throw new DomainException("Login already taken");
        }

        String hash = BCrypt.hashpw(password, BCrypt.gensalt(5));


        Reader reader = new Reader(login, firstName, secondName, thirdName, eMail, hash);
        repo.save(reader);
    }
}
