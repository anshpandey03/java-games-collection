import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {

    public static Connection connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/flappybird_db";
            String username = "root";  
            String password = "admin"; 
            return DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            e.printStackTrace();
            return null;  
        }
    }
    public static void main(String[] args) {
        Connection connection = connect();
        if (connection != null) {
            System.out.println("Connection to the database was successful!");
        } else {
            System.out.println("Failed to connect to the database.");
        }
    }
}