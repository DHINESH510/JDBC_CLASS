import java.sql.connection;
import java.sql.DriverManager;
import java.sql.Statement;
public class Appcreate {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/sample";
        String user = "root";
        String password = "root";
        String sql = "CREATE TABLE IF NOT EXISTS student (" +"id INT AUTO INCREMENT PRIMARY KEY," +"name VARCHAR(100)"+")";
        "id INT AUTO INCREMENT PRIMARY KEY,"+
        "name VARCHAR,(100) NOT NULL,"+
        "value VARCHAR(100)"+
        ")";
        try (Connection conn = DriverManager.getConnection(url, user,password);
              statement sint = conn.createStatement()) {
                System.out.println("Table 'data' created successfully.");
              } catch (Exception e) {   
                e.printStackTrace();
              }   
    }   
}                  