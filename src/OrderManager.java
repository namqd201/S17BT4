import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderManager {

    private static final String URL = "jdbc:mysql://localhost:3306/shop_db";
    private static final String USER = "root";
    private static final String PASSWORD = "123456"; // đổi theo máy bạn

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Thêm sản phẩm (kiểm tra trùng tên)
    public void addProduct(Product product) {
        String checkSql = "SELECT COUNT(*) FROM products WHERE name=?";
        String insertSql = "INSERT INTO products(name, price) VALUES (?, ?)";

        try (Connection conn = getConnection()) {
            PreparedStatement check = conn.prepareStatement(checkSql);
            check.setString(1, product.getName());
            ResultSet rs = check.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                System.out.println("❌ Sản phẩm đã tồn tại");
                return;
            }

            PreparedStatement ps = conn.prepareStatement(insertSql);
            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.executeUpdate();

            System.out.println("✔ Thêm sản phẩm thành công");
        } catch (SQLException e) {
            System.out.println("❌ Lỗi thêm sản phẩm: " + e.getMessage());
        }
    }

    // Cập nhật khách hàng
    public void updateCustomer(int customerId, Customer customer) {
        String sql = "UPDATE customers SET name=?, email=? WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());
            ps.setInt(3, customerId);

            if (ps.executeUpdate() == 0) {
                System.out.println("❌ Không tìm thấy khách hàng");
            } else {
                System.out.println("✔ Cập nhật khách hàng thành công");
            }
        } catch (SQLException e) {
            System.out.println("❌ Lỗi cập nhật khách hàng: " + e.getMessage());
        }
    }

    // Tạo đơn hàng mới
    public void createOrder(Order order) {
        String sql = "INSERT INTO orders(customer_id, order_date, total_amount) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, order.getCustomerId());
            ps.setDate(2, order.getOrderDate());
            ps.setDouble(3, order.getTotalAmount());
            ps.executeUpdate();

            System.out.println("✔ Tạo đơn hàng thành công");
        } catch (SQLException e) {
            System.out.println("❌ Lỗi tạo đơn hàng: " + e.getMessage());
        }
    }

    // Hiển thị tất cả đơn hàng
    public void listAllOrders() {
        String sql = """
                SELECT o.id, c.name, o.order_date, o.total_amount
                FROM orders o
                JOIN customers c ON o.customer_id = c.id
                """;
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- DANH SÁCH ĐƠN HÀNG ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getDate("order_date") + " | " +
                                rs.getDouble("total_amount")
                );
            }
        } catch (SQLException e) {
            System.out.println("❌ Lỗi hiển thị đơn hàng: " + e.getMessage());
        }
    }

    // Lấy đơn hàng theo khách hàng
    public void getOrdersByCustomer(int customerId) {
        String sql = "SELECT * FROM orders WHERE customer_id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getDate("order_date") + " | " +
                                rs.getDouble("total_amount")
                );
            }
        } catch (SQLException e) {
            System.out.println("❌ Lỗi tìm đơn hàng: " + e.getMessage());
        }
    }
}
