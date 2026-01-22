package ru.vsu.cs.MADpixel.ELibrary.domain.repositories;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.reader.Reader;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Mail;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Name;

import java.util.List;

public interface ReaderRepository extends Repository<Reader> {
    public Reader findByLogin (String login);
    public List<Reader> findByName (String firstName, String secondName, String thirdName);
    public List<Reader> findByName (String firstName, String thirdName);
    public List<Reader> findByFirstName (String firstName);
    public List<Reader> findBySecondName (String secondName);
    public List<Reader> findByThirdName (String thirdName);
    public List<Reader> findByMail (String eMail);
}
