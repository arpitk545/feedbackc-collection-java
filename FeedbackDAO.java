import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeedbackDAO {
    public boolean saveFeedback(Feedback feedback) {
        String query = "INSERT INTO feedbacks (name, email, service, rating, comments) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
             
            ps.setString(1, feedback.getName());
            ps.setString(2, feedback.getEmail());
            ps.setString(3, feedback.getService());
            ps.setInt(4, feedback.getRating());
            ps.setString(5, feedback.getComments());
            
            int rows = ps.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }

    // ✅ New Method: Get all feedbacks
    public List<Feedback> getAllFeedbacks() {
        List<Feedback> feedbackList = new ArrayList<>();
        String query = "SELECT * FROM feedbacks";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Feedback f = new Feedback(
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("service"),
                    rs.getInt("rating"),
                    rs.getString("comments")
                );
                feedbackList.add(f);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching feedbacks: " + e.getMessage());
        }
        return feedbackList;
    }
}
