import java.sql.*;
import java.util.Scanner;

public class StudentManager {
    static final String URL = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
    static final String USER = "system";
    static final String PASS = "oracle123";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected successfully!");

            // Table creation logic
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE Students (id NUMBER PRIMARY KEY, name VARCHAR2(100), course VARCHAR2(100))");
                System.out.println("Table 'Students' ready.");
            } catch (SQLException e) {
                if (e.getErrorCode() != 955) {
                    System.err.println("Table Creation Error: " + e.getMessage());
                }
            }

            while (true) {
                System.out.println("\n1. Bacche jor  2. baccha dikha  3. bacche mita  4. khel khatam");
                System.out.print("Choice: ");
                String input = scanner.nextLine();
                if (input.isEmpty()) continue;
                int choice = Integer.parseInt(input);

                if (choice == 1) {
                    // --- ADD LOGIC ---
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Course: ");
                    String course = scanner.nextLine();

                    String sql = "INSERT INTO Students (id, name, course) VALUES (?, ?, ?)";
                    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                        pstmt.setInt(1, id);
                        pstmt.setString(2, name);
                        pstmt.setString(3, course);
                        pstmt.executeUpdate();
                        System.out.println("Student added!");
                    }
                } 
                else if (choice == 2) {
                    // --- VIEW LOGIC ---
                    try (Statement stmt = conn.createStatement();
                         ResultSet rs = stmt.executeQuery("SELECT * FROM Students")) {
                        System.out.println("\n--- All Students ---");
                        boolean found = false;
                        while (rs.next()) {
                            found = true;
                            System.out.println("ID: " + rs.getInt("id") + " | Name: " + rs.getString("name") + " | Course: " + rs.getString("course"));
                        }
                        if (!found) System.out.println("No records found.");
                    }
                } 
                else if (choice == 3) {
                    // --- DELETE LOGIC ---
                    System.out.println("Enter the id of the student you want to delete:");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        String sql = "DELETE FROM Students WHERE id = ?";

                        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                            pstmt.setInt(1, id);
                            int rowsDeleted = pstmt.executeUpdate();
                            if (rowsDeleted > 0) {
                                System.out.println("Success! Data uda diya gaya.");
                            } else {
                                System.out.println("Khel khatam! Is ID ka koi student nahi hai.");
                            }
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Bhai number daalo (jaise 1, 2, 3)");
                    }
                } 
                else if (choice == 4) {
                    System.out.println("Exiting...");
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
