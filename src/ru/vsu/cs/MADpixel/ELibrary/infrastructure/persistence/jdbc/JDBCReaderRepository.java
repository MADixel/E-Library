package ru.vsu.cs.MADpixel.ELibrary.infrastructure.persistence.jdbc;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.reader.Reader;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.ReaderRepository;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Bookmark;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Mail;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Name;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static ru.vsu.cs.MADpixel.ELibrary.infrastructure.persistence.jdbc.DatabaseConnection.getConnection;

public class JDBCReaderRepository implements ReaderRepository {
    @Override
    public List<Reader> findByName(String firstName, String secondName, String thirdName) {
        String sql = """
                SELECT login, first_name, second_name, third_name, "e-mail", hash
                FROM "Reader"
                WHERE first_name = ? AND second_name = ? AND third_name = ?
                """;

        List<Reader> readers = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, firstName);
            ps.setObject(2, secondName);
            ps.setObject(3, thirdName);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Reader reader = new Reader(
                        rs.getString("login"),
                        rs.getString("first_name"),
                        rs.getString("second_name"),
                        rs.getString("third_name"),
                        rs.getString("e-mail"),
                        rs.getString("hash")
                );

                loadBookmarksForReader(reader);
                readers.add(reader);
            }

        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }

        return readers;
    }

    @Override
    public List<Reader> findByName(String firstName, String thirdName) {
        String sql = """
                SELECT login, first_name, second_name, third_name, "e-mail", hash
                FROM "Reader"
                WHERE first_name = ? AND third_name = ?
                """;

        List<Reader> readers = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, firstName);
            ps.setObject(2, thirdName);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Reader reader = new Reader(
                        rs.getString("login"),
                        rs.getString("first_name"),
                        rs.getString("second_name"),
                        rs.getString("third_name"),
                        rs.getString("e-mail"),
                        rs.getString("hash")
                );

                loadBookmarksForReader(reader);
                readers.add(reader);
            }

        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }

        return readers;

    }

    @Override
    public List<Reader> findByFirstName(String firstName) {
        String sql = """
                SELECT login, first_name, second_name, third_name, "e-mail", hash
                FROM "Reader"
                WHERE first_name = ?
                """;

        return find(firstName, sql);
    }

    @Override
    public List<Reader> findBySecondName(String secondName) {
        String sql = """
                SELECT login, first_name, second_name, third_name, "e-mail", hash
                FROM "Reader"
                WHERE second_name = ?
                """;

        return find(secondName, sql);
    }

    @Override
    public List<Reader> findByThirdName(String thirdName) {
        String sql = """
                SELECT login, first_name, second_name, third_name, "e-mail", hash
                FROM "Reader"
                WHERE third_name = ?
                """;

        return find(thirdName, sql);
    }

    @Override
    public List<Reader> findByMail(String eMail) {
        String sql = """
                SELECT login, first_name, second_name, third_name, "e-mail", hash
                FROM "Reader"
                WHERE "e-mail" = ?
                """;

        return find(eMail, sql);
    }

    @Override
    public Reader findByLogin(String login) {
        String sql = """
                SELECT login, first_name, second_name, third_name, "e-mail", hash
                FROM "Reader"
                WHERE login = ?
                """;

        List<Reader> readers = find(login, sql);
        if (readers.isEmpty()) {
            return  null;
        }
        return readers.getFirst();
    }

    @Override
    public void delete(UUID id) {

    }

    private List<Reader> find (Object value, String sql) {
        List<Reader> readers = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, value);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Reader reader = new Reader(
                        rs.getString("login"),
                        rs.getString("first_name"),
                        rs.getString("second_name"),
                        rs.getString("third_name"),
                        rs.getString("e-mail"),
                        rs.getString("hash")
                );

                loadBookmarksForReader(reader);
                readers.add(reader);
            }

        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
        return readers;
    }


    @Override
    public void save(Reader entity) throws SQLException {
        Connection conn = getConnection();
        conn.setAutoCommit(false);

        String checkSQL = """
                SELECT login FROM "Reader" WHERE login = ?
                """;

        try (PreparedStatement ps = conn.prepareStatement(checkSQL)){
            ps.setString(1, entity.getLogin());
            if (ps.executeQuery().next()) {
                update(entity, conn);
            } else {
                insert(entity, conn);
            }
        }

        conn.commit();
    }

    private void insert(Reader entity, Connection conn) throws SQLException {
        String sql = """
                INSERT INTO "Reader" (login, first_name, second_name, third_name, "e-mail", hash) VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entity.getLogin());
            ps.setString(2, entity.getFirstName());
            ps.setString(3, entity.getSecondName());
            ps.setString(4, entity.getThirdName());
            ps.setString(5, entity.geteMail());
            ps.setString(6, entity.getHash());
            ps.executeUpdate();
        }

        sql = """
              INSERT INTO "Reader_book" (login, bookmark, book_id) VALUES (?, ?, ?)
              """;
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            List<Bookmark> bookmarks = entity.getBookmarks();

            for (Bookmark bookmark : bookmarks) {
                ps.setString(1, entity.getLogin());
                ps.setInt(2, bookmark.getBookmark());
                ps.setObject(3, bookmark.getBookId());
                ps.executeUpdate();
            }
        }

    }

    private void update(Reader entity, Connection conn) throws SQLException {
        String sql = """
                UPDATE "Reader"
                SET first_name = ?, second_name = ?, third_name = ?, "e-mail" = ?, hash = ?
                WHERE login = ?
                """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entity.getFirstName());
            ps.setString(2, entity.getSecondName());
            ps.setString(3, entity.getThirdName());
            ps.setString(4, entity.geteMail());
            ps.setString(5, entity.getHash());
            ps.setString(6, entity.getLogin());
            ps.executeUpdate();
        }
    }

    private void loadBookmarksForReader (Reader reader) {
        String sql = """
                SELECT bookmark, book_id FROM "Reader_book"
                WHERE login = ?
                """;

        try (Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, reader.getLogin());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                reader.addBookmark(new Bookmark(rs.getInt("bookmark"), UUID.fromString(rs.getString("book_id"))));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
