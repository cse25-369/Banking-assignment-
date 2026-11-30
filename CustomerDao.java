package dao;

import model.Customer;
import java.sql.*;

public class CustomerDAO {
    public Customer getCustomer(String customerId) {
        String sql = "SELECT * FROM customers WHERE customerId = ?";
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, customerId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Customer(
                    rs.getString("customerId"),
                    rs.getString("firstname"),
                    rs.getString("surname"),
                    rs.getString("address")
                );
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
