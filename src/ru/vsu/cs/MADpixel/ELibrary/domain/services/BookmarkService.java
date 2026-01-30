package ru.vsu.cs.MADpixel.ELibrary.domain.services;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Book;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.reader.Reader;
import ru.vsu.cs.MADpixel.ELibrary.domain.exception.DomainException;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.BookRepository;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.ReaderRepository;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Bookmark;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class BookmarkService {

    public void addOrUpdateBookmark (Bookmark bookmark, Reader reader) {

        List<Bookmark> bookmarks = reader.getBookmarks();

        for (Bookmark bm : bookmarks) {
            if (bm.getBookId().equals(bookmark.getBookId())) {
                reader.updateBookmark(bookmark);
                return;
            }
        }

        reader.addBookmark(bookmark);


    }
}
