package ru.vsu.cs.MADpixel.ELibrary.infrastructure.persistence.jdbc;

import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.AgeLimit;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Book;
import ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.Genre;
import ru.vsu.cs.MADpixel.ELibrary.domain.repositories.BookRepository;
import ru.vsu.cs.MADpixel.ELibrary.domain.value_objects.Name;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static ru.vsu.cs.MADpixel.ELibrary.infrastructure.persistence.jdbc.DatabaseConnection.getConnection;

public class JDBCBookRepository implements BookRepository {


    @Override
    public List<Book> findByAuthor(Name author) {
        String sql = """
                SELECT al.limit_value, b.book_id,b.author, b.title, b.publisher, al.agelimit_id, b.content_path
                FROM "Book" b
                LEFT JOIN "Age_limit" al ON b.agelimit_id = al.agelimit_id
                WHERE b.author = ?
                """;

        return find(author.getName(), sql);
    }

    @Override
    public List<Book> findByTitle(Name title) {
        String sql = """
                SELECT al.limit_value, b.book_id,b.author, b.title, b.publisher, al.agelimit_id, b.content_path
                FROM "Book" b
                LEFT JOIN "Age_limit" al ON b.agelimit_id = al.agelimit_id
                WHERE b.title = ?
                """;

       return find(title.getName(), sql);
    }

    @Override
    public List<Book> findByPublisher(Name publisher) {
        String sql = """
                SELECT al.limit_value, b.book_id,b.author, b.title, b.publisher, al.agelimit_id, b.content_path
                FROM "Book" b
                LEFT JOIN "Age_limit" al ON b.agelimit_id = al.agelimit_id
                WHERE b.publisher = ?
                """;

       return find(publisher.getName(), sql);
    }

    @Override
    public List<Book> findByGenre(String genre) {
        List<Book> books = new ArrayList<>();
        String sql = """
                SELECT g.genre_id, g.genre, bg.book_id
                FROM "Genre" g
                LEFT JOIN "Book_genre" bg ON g.genre_id = bg.genre_id
                WHERE g.genre = ?
                """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, genre);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                books.add(findByKey(UUID.fromString(rs.getString("book_id"))));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return books;

    }

    @Override
    public List<Book> findByAgeLimit(AgeLimit limit) {
        String sql = """
                SELECT al.limit_value, b.book_id,b.author, b.title, b.publisher, al.agelimit_id, b.content_path
                FROM "Book" b
                LEFT JOIN "Age_limit" al ON b.agelimit_id = al.agelimit_id
                WHERE al.limit_value = ?
                """;


        return find(limit.getAgeLimit(), sql);
    }

    @Override
    public List<Book> findByAuthorOrTitle(String value) {
        List<Book> bookList = new ArrayList<>(findByAuthorLike(new Name(value)));
        bookList.addAll(findByTitleLike(new Name(value)));
        return bookList;
    }

    @Override
    public List<Book> findAll() {
        String sql = """
                SELECT al.limit_value, b.book_id,b.author, b.title, b.publisher, al.agelimit_id, b.content_path
                FROM "Book" b
                LEFT JOIN "Age_limit" al ON b.agelimit_id = al.agelimit_id
                """;

        List<Book> books = new ArrayList<>();

        try (Connection conn = getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                String limitValue = rs.getString("limit_value");
                UUID limit_id = UUID.fromString(rs.getString("agelimit_id"));

                AgeLimit ageLimit = new AgeLimit(limit_id, limitValue);
                Book book = new Book(
                        UUID.fromString(rs.getString("book_id")),
                        rs.getString("author"),
                        rs.getString("title"),
                        rs.getString("publisher"),
                        ageLimit,
                        rs.getString("content_path")
                );
                loadGenresForBook(conn, book);

                books.add(book);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return books;
    }

    @Override
    public Book findByKey(UUID id) {
        String sql = """
                SELECT al.limit_value, b.book_id,b.author, b.title, b.publisher, al.agelimit_id, b.content_path
                FROM "Book" b
                LEFT JOIN "Age_limit" al ON b.agelimit_id = al.agelimit_id
                WHERE b.book_id = ?
                """;

        return find(id, sql).getFirst();
    }

    private List<Book> findByTitleLike (Name title) {
        String sql = """
                SELECT al.limit_value, b.book_id,b.author, b.title, b.publisher, al.agelimit_id, b.content_path
                FROM "Book" b
                LEFT JOIN "Age_limit" al ON b.agelimit_id = al.agelimit_id
                WHERE b.title LIKE ?
                """;

        return find("%" + title.getName() + "%", sql);
    }

    private List<Book> findByAuthorLike (Name author) {
        String sql = """
                SELECT al.limit_value, b.book_id,b.author, b.title, b.publisher, al.agelimit_id, b.content_path
                FROM "Book" b
                LEFT JOIN "Age_limit" al ON b.agelimit_id = al.agelimit_id
                WHERE b.author LIKE ?
                """;

        return find("%" + author.getName() + "%", sql);
    }

    private List<Book> find (Object value, String sql)  {
        List<Book> books = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setObject(1,  value);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String limitValue = rs.getString("limit_value");
                UUID limit_id = UUID.fromString(rs.getString("agelimit_id"));

                AgeLimit ageLimit = new AgeLimit(limit_id, limitValue);
                Book book = new Book(
                        UUID.fromString(rs.getString("book_id")),
                        rs.getString("author"),
                        rs.getString("title"),
                        rs.getString("publisher"),
                        ageLimit,
                        rs.getString("content_path")
                );
                loadGenresForBook(conn, book);

                books.add(book);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return books;
    }

    private void loadGenresForBook(Connection conn, Book book) throws SQLException {
        String sql = """
                SELECT g.genre, g.genre_id
                FROM "Genre" g
                JOIN "Book_genre" bg ON g.genre_id = bg.genre_id
                JOIN "Book" b ON bg.book_id = b.book_id
                WHERE b.book_id = ?
                """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, book.getBookID());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                book.addGenre(new Genre(UUID.fromString(rs.getString("genre_id")), rs.getString("genre")));
            }
        }
    }


    @Override
    public void delete(UUID id) throws SQLException {
        Connection conn = getConnection();
        String sql = """
                BEGIN;
                DELETE FROM "Reader_book" WHERE book_id = ?;
                DELETE FROM "Book_genre" WHERE book_id = ?;
                DELETE FROM "Book" WHERE book_id = ?;
                COMMIT;
                """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, id);
            ps.setObject(2, id);
            ps.setObject(3, id);
            ps.executeUpdate();
        }

    }



    @Override
    public void save(Book entity) throws SQLException {
        Connection conn = getConnection();
        boolean autoCommitWas = conn.getAutoCommit();
        conn.setAutoCommit(false);

        String checkSQL = """
                SELECT book_id FROM "Book" WHERE book_id = ?
                """;
        try (PreparedStatement ps = conn.prepareStatement(checkSQL)) {
            ps.setObject(1, entity.getBookID());

            if (ps.executeQuery().next()) {
                update(entity, conn);
            } else {
                insert(entity, conn);
            }
        }

        conn.commit();


    }

    private void insert (Book entity, Connection conn) throws SQLException {
        String checkSql = "SELECT limit_value, agelimit_id FROM \"Age_limit\" WHERE limit_value = ? LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(checkSql)) {
            ps.setString(1, entity.getAgeLimit().getAgeLimit());
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                insertLimit(entity.getAgeLimit(), conn);
            } else {
                entity.getAgeLimit().setLimitID(rs.getString("agelimit_id"));
            }
        } catch (SQLException e) {
            conn.rollback();
            throw new RuntimeException(e);
        }

        checkSql = "SELECT genre, genre_id FROM  \"Genre\" WHERE genre = ? LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(checkSql)) {
            List<Genre> genres = entity.getGenres();
            for (Genre gen : genres) {
                ps.setString(1, gen.getGenreName());
                ResultSet rs = ps.executeQuery();
                if (!rs.next()) {
                    insertGenre(gen, conn);
                } else {
                    gen.setGenreId(rs.getString("genre_id"));
                }
            }

        } catch (SQLException e) {
            conn.rollback();
            throw new RuntimeException(e);
        }


        String sql = "INSERT INTO \"Book\" (book_id, author, title, publisher, agelimit_id, content_path) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, entity.getBookID());
            ps.setString(2, entity.getAuthor());
            ps.setString(3, entity.getTitle());
            ps.setString(4, entity.getPublisher());
            ps.setObject(5, entity.getAgeLimit().getLimitID());
            ps.setString(6, entity.getContentPath());
            ps.executeUpdate();
        } catch (SQLException e) {
            conn.rollback();
            throw new RuntimeException(e);
        }

        sql = "INSERT INTO \"Book_genre\" (book_id, genre_id) VALUES (? , ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Genre gen : entity.getGenres()) {
                ps.setObject(1, entity.getBookID());
                ps.setObject(2, gen.getGenreId());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            conn.rollback();
            throw new RuntimeException(e);
        }
    }

    private void update(Book entity, Connection conn) throws SQLException {
        String checkSql = "SELECT limit_value, agelimit_id FROM \"Age_limit\" WHERE limit_value = ? LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(checkSql)) {
            ps.setString(1, entity.getAgeLimit().getAgeLimit());
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                insertLimit(entity.getAgeLimit(), conn);
            } else {
                entity.getAgeLimit().setLimitID(rs.getString("agelimit_id"));
            }
        } catch (SQLException e) {
            conn.rollback();
            throw new RuntimeException(e);
        }

        checkSql = "SELECT genre, genre_id FROM  \"Genre\" WHERE genre = ? LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(checkSql)) {
            List<Genre> genres = entity.getGenres();
            for (Genre gen : genres) {
                ps.setString(1, gen.getGenreName());
                ResultSet rs = ps.executeQuery();
                if (!rs.next()) {
                    insertGenre(gen, conn);
                } else {
                    gen.setGenreId(rs.getString("genre_id"));
                }
            }

        } catch (SQLException e) {
            conn.rollback();
            throw new RuntimeException(e);
        }

        String sql = """
                UPDATE "Book"
                SET author = ?, title = ?, publisher = ?, agelimit_id = ?, content_path = ?
                WHERE book_id = ?
                """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entity.getAuthor());
            ps.setString(2, entity.getTitle());
            ps.setString(3, entity.getPublisher());
            ps.setObject(4, entity.getAgeLimit().getLimitID());
            ps.setString(5, entity.getContentPath());
            ps.setObject(6, entity.getBookID());
            ps.executeUpdate();
        }

        
    }


    private void insertGenre(Genre gen, Connection conn) throws SQLException {
        String sql = "INSERT INTO  \"Genre\" (genre_id, genre) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, gen.getGenreId());
            ps.setString(2, gen.getGenreName());
            ps.executeUpdate();
        } catch (SQLException e) {
            conn.rollback();
            throw new RuntimeException(e);
        }
    }

    private void insertLimit(AgeLimit ageLimit, Connection conn) throws SQLException {
        String sql = "INSERT INTO  \"Age_limit\" (agelimit_id, limit_value) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, ageLimit.getLimitID());
            ps.setString(2, ageLimit.getAgeLimit());
            ps.executeUpdate();
        } catch (SQLException e) {
            conn.rollback();
            throw new RuntimeException(e);
        }
    }


}
