package ru.vsu.cs.MADpixel.ELibrary.domain.services;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.reader.Reader;
import ru.vsu.cs.MADpixel.ELibrary.domain.exception.DomainException;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.ReaderRepository;

public class ProfileService {
    private final ReaderRepository readerRepo;

    public ProfileService(ReaderRepository readerRepo) {
        this.readerRepo = readerRepo;
    }

    public Reader getProfile(String login) {
        Reader reader = readerRepo.findByLogin(login);
        if (reader == null) {
            throw new DomainException("Reader not found");
        }

        return reader;
    }

}
