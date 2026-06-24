package org.example;

import java.sql.*;

public class Library {

    private Connection con;
    private Statement st;

    public Library() {
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/librarydb",
                    "root",
                    "root"
            );

            st = con.createStatement();
            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add Book
    public void addBook(Book book) {
        try {
            String sql = "INSERT INTO book VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, book.getBookId());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getBookName());
            ps.setBoolean(4, false);
            ps.setString(5, book.getBookType());

            ps.executeUpdate();

            System.out.println("Book Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display All Books
    public void displayBooks() {
        try {

            String sql = "SELECT * FROM book";

            ResultSet rs = st.executeQuery(sql);

            boolean found = false;

            while (rs.next()) {

                found = true;

                Book book = new Book(
                        rs.getInt("book_id"),
                        rs.getString("book_name"),
                        rs.getString("author"),
                        rs.getString("book_type")
                );

                book.setIssued(rs.getBoolean("is_issued"));

                book.displayBookInfo();
                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No Books Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display Available Books
    public void displayAvailableBooks() {
        try {

            String sql = "SELECT * FROM book WHERE is_issued = false";

            ResultSet rs = st.executeQuery(sql);

            boolean found = false;

            while (rs.next()) {

                found = true;

                Book book = new Book(
                        rs.getInt("book_id"),
                        rs.getString("book_name"),
                        rs.getString("author"),
                        rs.getString("book_type")
                );

                book.setIssued(rs.getBoolean("is_issued"));

                book.displayBookInfo();
                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No Available Books Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search Book By ID
    public Book searchBookById(int bookId) {

        try {

            String sql = "SELECT * FROM book WHERE book_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Book book = new Book(
                        rs.getInt("book_id"),
                        rs.getString("book_name"),
                        rs.getString("author"),
                        rs.getString("book_type")
                );

                book.setIssued(rs.getBoolean("is_issued"));

                return book;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Search Book By Title
    public Book searchBookByTitle(String bookName) {

        try {

            String sql = "SELECT * FROM book WHERE book_name = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, bookName);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Book book = new Book(
                        rs.getInt("book_id"),
                        rs.getString("book_name"),
                        rs.getString("author"),
                        rs.getString("book_type")
                );

                book.setIssued(rs.getBoolean("is_issued"));

                return book;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Issue Book
    public void issueBook(int bookId) {

        try {

            String sql = "SELECT * FROM book WHERE book_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Book Not Found");
                return;
            }

            if (rs.getBoolean("is_issued")) {
                System.out.println("Book Already Issued");
                return;
            }

            String updateSql =
                    "UPDATE book SET is_issued = true WHERE book_id = ?";

            PreparedStatement updatePs =
                    con.prepareStatement(updateSql);

            updatePs.setInt(1, bookId);

            updatePs.executeUpdate();

            System.out.println("Book Issued Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Return Book
    public void returnBook(int bookId) {

        try {

            String sql = "SELECT * FROM book WHERE book_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Book Not Found");
                return;
            }

            if (!rs.getBoolean("is_issued")) {
                System.out.println("Book Already Returned");
                return;
            }

            String updateSql =
                    "UPDATE book SET is_issued = false WHERE book_id = ?";

            PreparedStatement updatePs =
                    con.prepareStatement(updateSql);

            updatePs.setInt(1, bookId);

            updatePs.executeUpdate();

            System.out.println("Book Returned Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Remove Book
    public void removeBook(int bookId) {

        try {

            String sql = "SELECT * FROM book WHERE book_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Book Not Found");
                return;
            }

            String deleteSql =
                    "DELETE FROM book WHERE book_id = ?";

            PreparedStatement deletePs =
                    con.prepareStatement(deleteSql);

            deletePs.setInt(1, bookId);

            deletePs.executeUpdate();

            System.out.println("Book Removed Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}