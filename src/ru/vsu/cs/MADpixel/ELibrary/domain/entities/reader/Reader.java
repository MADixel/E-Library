package ru.vsu.cs.MADpixel.ELibrary.domain.entities.reader;

import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Bookmark;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Mail;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Name;

import java.util.*;

public class Reader {
    private String login;

    private Name firstName;

    private String secondName;

    private Name thirdName;

    private Mail eMail;

    private String hash;

    private List<Bookmark> bookmarks;

    public Reader(String login, String firstName, String secondName, String thirdName, String eMail, String hash) throws Exception {
        this.login = login;
        this.firstName = new Name(firstName);
        this.secondName = secondName;
        this.thirdName = new Name(thirdName);
        this.eMail = new Mail(eMail);
        this.bookmarks = new ArrayList<>();
        this.hash = hash;
    }

    public String getLogin() {
        return login;
    }

    public String getFirstName() {
        return firstName.getName();
    }

    public String getSecondName() {
        return secondName;
    }

    public String getThirdName() {
        return thirdName.getName();
    }

    public String geteMail() {
        return eMail.geteMail();
    }

    public List<Bookmark> getBookmarks() {
        return bookmarks;
    }

    public void setBookmarks(List<Bookmark> bookmarks) {
        this.bookmarks = bookmarks;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public void addBookmark (Bookmark bookmark) {
        for (Bookmark bm : bookmarks) {
            if (bm.equals(bookmark))
                return;
        }
        bookmarks.add(bookmark);
    }

    public void updateBookmark (Bookmark bookmark) {
        for (int i = 0; i < bookmarks.size(); i++) {
            if (bookmarks.get(i).getBookId() == bookmark.getBookId()) {
                bookmarks.set(i, bookmark);
            }
        }
    }

    public void setFirstName(Name firstName) {
        this.firstName = firstName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public void setThirdName(Name thirdName) {
        this.thirdName = thirdName;
    }

    public void seteMail(Mail eMail) {
        this.eMail = eMail;
    }

    @Override
    public String toString() {
        return "ru.vsu.cs.MADpixel.ELibrary.domain.entities.reader.Reader{" +
               "login='" + getLogin() + '\'' +
               ", firstName=" + getFirstName() +
               ", secondName='" + getSecondName() + '\'' +
               ", thirdName=" + getThirdName() +
               ", eMail=" + geteMail() +
               ", bookmarks=" + getBookmarks() +
               '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Reader reader = (Reader) o;
        return login == reader.login && Objects.equals(firstName, reader.firstName) && Objects.equals(secondName, reader.secondName) && Objects.equals(thirdName, reader.thirdName) && Objects.equals(eMail, reader.eMail) && Objects.equals(bookmarks, reader.bookmarks);
    }

    @Override
    public int hashCode() {
        return Objects.hash(login, firstName, secondName, thirdName, eMail, bookmarks);
    }


}
