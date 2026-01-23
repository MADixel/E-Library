package ru.vsu.cs.MADpixel.ELibrary.domain.repositories;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.reader.Reader;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Mail;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Name;

import java.util.List;

public interface ReaderRepository extends Repository<Reader> {
    Reader findByLogin (String login);
    List<Reader> findByName (String firstName, String secondName, String thirdName);
    List<Reader> findByName (String firstName, String thirdName);
    List<Reader> findByFirstName (String firstName);
    List<Reader> findBySecondName (String secondName);
    List<Reader> findByThirdName (String thirdName);
    List<Reader> findByMail (String eMail);
}
