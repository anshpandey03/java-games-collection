import java.sql.*;

public class HighScoreManager {

    // Method to insert a high score into the database
    public void insertHighScore(int score) {
        try (Connection connection = DBConnection.connect()) {  // Establish DB connection
            // SQL query to insert player's score
            String query = "INSERT INTO high_scores (score) VALUES (?)";
            PreparedStatement statement = connection.prepareStatement(query);

            // Set the score as query parameter
            statement.setInt(1, score);  // Player's score (index 1)

            // Execute the insert query
            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("High score inserted successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int getTopScore() {
        int topScore = 0;
    try (Connection connection = DBConnection.connect()) {
        String query = "SELECT MAX(score) AS top_score FROM high_scores";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(query);

        if (resultSet.next()) {
            topScore = resultSet.getInt("top_score");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return topScore;
    }
}