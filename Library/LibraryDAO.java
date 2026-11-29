import java.sql.*;

public class LibraryDAO {

    // 1. INSERT BOOK
    public void addBook(Book b) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO books VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, b.getBookId());
            ps.setString(2, b.getBookName());
            ps.setString(3, b.getAuthor());
            ps.setInt(4, b.getAvailableCopies());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Book added successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. DISPLAY ALL BOOKS
    public void displayBooks() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM books";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- ALL BOOKS -----");

            while (rs.next()) {

                System.out.println("Book ID: " +
                    rs.getInt("bookId"));

                System.out.println("Book Name: " +
                    rs.getString("bookName"));

                System.out.println("Author: " +
                    rs.getString("author"));

                System.out.println("Available Copies: " +
                    rs.getInt("availableCopies"));

                System.out.println("--------------------");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3. SEARCH BOOK USING ID
    public void searchBook(int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "SELECT * FROM books WHERE bookId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nBook Found!");

                System.out.println("Book ID: " +
                    rs.getInt("bookId"));

                System.out.println("Book Name: " +
                    rs.getString("bookName"));

                System.out.println("Author: " +
                    rs.getString("author"));

                System.out.println("Available Copies: " +
                    rs.getInt("availableCopies"));

            } else {
                System.out.println("Book not found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4. REGISTER MEMBER
    public void registerMember(LibraryMember m) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO members VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, m.getMemberId());
            ps.setString(2, m.getMemberName());
            ps.setString(3, m.getMemberType());

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println(
                    m.getMemberType() + " registered successfully!"
                );

                System.out.println("Borrow Limit: " +
                    m.calculateBorrowLimit());
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 5. ISSUE BOOK
    public void issueBook(int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "UPDATE books SET availableCopies = availableCopies - 1 WHERE bookId = ? AND availableCopies > 0";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, bookId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book not available or not found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 6. RETURN BOOK
    public void returnBook(int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "UPDATE books SET availableCopies = availableCopies + 1 WHERE bookId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, bookId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Book not found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 7. DISPLAY AVAILABLE BOOKS
    public void displayAvailableBooks() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "SELECT * FROM books WHERE availableCopies > 0";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- AVAILABLE BOOKS -----");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Book ID: " +
                    rs.getInt("bookId"));

                System.out.println("Book Name: " +
                    rs.getString("bookName"));

                System.out.println("Author: " +
                    rs.getString("author"));

                System.out.println("Available Copies: " +
                    rs.getInt("availableCopies"));

                System.out.println("--------------------");
            }

            if (!found) {
                System.out.println("No books available!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}