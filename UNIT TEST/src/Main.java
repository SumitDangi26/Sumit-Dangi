import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/TEST";
        String user = "root";        // your username
        String password = "root"; // your password

        Connection con = null;
        PreparedStatement psInsert = null;
        PreparedStatement psUpdate = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // 1. Load Driver (optional in newer versions)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish Connection
            con = DriverManager.getConnection(url, user, password);

            // 3. Insert Records
            String insertQuery = "INSERT INTO employee VALUES (?, ?, ?, ?)";
            psInsert = con.prepareStatement(insertQuery);

            // Employee 1
            psInsert.setInt(1, 1);
            psInsert.setString(2, "Rahul");
            psInsert.setString(3, "IT");
            psInsert.setInt(4, 30000);
            psInsert.executeUpdate();

            // Employee 2
            psInsert.setInt(1, 2);
            psInsert.setString(2, "Aman");
            psInsert.setString(3, "HR");
            psInsert.setInt(4, 25000);
            psInsert.executeUpdate();

            // 4. Update Salary
            String updateQuery = "UPDATE employee SET salary = ? WHERE id = ?";
            psUpdate = con.prepareStatement(updateQuery);
            psUpdate.setInt(1, 35000);
            psUpdate.setInt(2, 1);
            psUpdate.executeUpdate();

            // 5. Retrieve Data
            stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT * FROM employee");

            System.out.println("Employee Records:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getString("department") + " " +
                                rs.getInt("salary")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (psInsert != null) psInsert.close();
                if (psUpdate != null) psUpdate.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}