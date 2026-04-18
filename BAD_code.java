import java.util.*;
import java.sql.*;

public class BadCodeExample {

    // 🔐 Hardcoded credentials (Security issue)
    private static final String DB_URL = "jdbc:mysql://localhost:3306/test";
    private static final String USER = "admin";
    private static final String PASS = "password123";

    public static void main(String[] args) {

        // ⚠️ No input validation (can cause issues)
        String userInput = args.length > 0 ? args[0] : "default";

        // 🔥 SQL Injection vulnerability
        List<String> data = getDataFromDB(
            "SELECT * FROM users WHERE name = '" + userInput + "'"
        );

        processData(data);

        // ⚠️ Potential NullPointerException
        System.out.println("Length: " + getLength(null));
    }

    // ❌ Bad resource handling + SQL Injection risk
    public static List<String> getDataFromDB(String query) {
        List<String> results = new ArrayList<>();

        try {
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);

            // ❌ Should use PreparedStatement instead
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                results.add(rs.getString("name"));
            }

            // ❌ Missing close() → resource leak

        } catch (Exception e) {
            // ❌ Poor error handling
            e.printStackTrace();
        }

        return results;
    }

    // ❌ Inefficient algorithm (O(n^2))
    public static void processData(List<String> data) {
        for (int i = 0; i < data.size(); i++) {
            for (int j = 0; j < data.size(); j++) {
                if (data.get(i).equals(data.get(j)) && i != j) {
                    System.out.println("Duplicate: " + data.get(i));
                }
            }
        }
    }

    // ❌ Unnecessary object creation
    public void inefficientLoop() {
        for (int i = 0; i < 10000; i++) {
            String s = new String("Hello"); // wasteful
            System.out.println(s);
        }
    }

    // ❌ Null pointer risk
    public static int getLength(String input) {
        return input.length();
    }
}
