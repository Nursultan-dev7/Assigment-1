import java.sql.*;

public class BookDAO {

    public static void insertBook(String title, String author, int year) {
        String sql =
                "INSERT INTO books (title, author, publish_year, library_id) VALUES (?, ?, ?, 1)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, year);
            ps.executeUpdate();

            System.out.println("Book inserted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void getBooks() {
        String sql = "SELECT * FROM books";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("book_id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("publish_year")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public static void updateBookYear(int id, int year) {
        String sql = "UPDATE books SET publish_year=? WHERE book_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, year);
            ps.setInt(2, id);
            ps.executeUpdate();

            System.out.println("Book updated");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deleteBook(int id) {
        String sql = "DELETE FROM books WHERE book_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Book deleted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
