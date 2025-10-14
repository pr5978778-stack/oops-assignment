import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.opencsv.CSVReader;

public class ETLPipeline {
    public static void main(String[] args) {
        System.out.println("Starting ETL Pipeline...");
        String jdbcURL = "jdbc:mysql://localhost:3306/studentDB";
        String username = "root";
        String password = "yourpassword";
        String csvFilePath = "students.csv";

        try {
            Connection connection = DriverManager.getConnection(jdbcURL, username, password);
            connection.createStatement().executeUpdate("TRUNCATE TABLE students");
            CSVReader reader = new CSVReader(new FileReader(csvFilePath));
            String[] nextLine;
            reader.readNext();
            String sql = "INSERT INTO students (Name, Age, Grade) VALUES (?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);

            while ((nextLine = reader.readNext()) != null) {
                String name = nextLine[0].trim().toUpperCase();
                int age = Integer.parseInt(nextLine[1].trim());
                String grade = nextLine[2].trim().toUpperCase();
                statement.setString(1, name);
                statement.setInt(2, age);
                statement.setString(3, grade);
                statement.executeUpdate();
            }

            reader.close();
            System.out.println("=== Final Loaded Data ===");
            ResultSet rs = connection.createStatement().executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println("Name: " + rs.getString("Name") + ", Age: " + rs.getInt("Age") + ", Grade: " + rs.getString("Grade"));
            }

            rs.close();
            statement.close();
            connection.close();
            System.out.println("ETL Process Completed Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
