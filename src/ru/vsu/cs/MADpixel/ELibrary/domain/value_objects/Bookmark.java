package ru.vsu.cs.MADpixel.ELibrary.domain.value_objects;

import java.util.Objects;
import java.util.UUID;

public class Bookmark {
    final private int bookmark;

    final private UUID bookId;

    public Bookmark(int bookmark, UUID bookId) {
        this.bookmark = bookmark;
        this.bookId = bookId;
    }

    public int getBookmark() {
        return bookmark;
    }

    public UUID getBookId() {
        return bookId;
    }

    @Override
    public String toString() {
        return "ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Bookmark{" +
                "bookmark=" + getBookmark() +
                ", bookId=" + getBookId() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Bookmark bookmark1 = (Bookmark) o;
        return bookmark == bookmark1.bookmark && Objects.equals(bookId, bookmark1.bookId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookmark, bookId);
    }
}
