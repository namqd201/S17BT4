import java.sql.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== SHOP MANAGEMENT ===");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Cập nhật khách hàng");
            System.out.println("3. Tạo đơn hàng");
            System.out.println("4. Hiển thị đơn hàng");
            System.out.println("5. Tìm đơn hàng theo khách hàng");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            try {
                switch (sc.nextLine()) {
                    case "1":
                        System.out.print("Tên SP: ");
                        String name = sc.nextLine();
                        System.out.print("Giá: ");
                        double price = Double.parseDouble(sc.nextLine());

                        if (name.isEmpty()) throw new IllegalArgumentException("Tên không được trống");

                        manager.addProduct(new Product(name, price));
                        break;

                    case "2":
                        System.out.print("ID KH: ");
                        int cid = Integer.parseInt(sc.nextLine());
                        System.out.print("Tên mới: ");
                        String cname = sc.nextLine();
                        System.out.print("Email mới: ");
                        String email = sc.nextLine();

                        manager.updateCustomer(cid, new Customer(cname, email));
                        break;

                    case "3":
                        System.out.print("ID KH: ");
                        int customerId = Integer.parseInt(sc.nextLine());
                        System.out.print("Tổng tiền: ");
                        double total = Double.parseDouble(sc.nextLine());

                        manager.createOrder(
                                new Order(customerId, new Date(System.currentTimeMillis()), total)
                        );
                        break;

                    case "4":
                        manager.listAllOrders();
                        break;

                    case "5":
                        System.out.print("ID KH: ");
                        manager.getOrdersByCustomer(Integer.parseInt(sc.nextLine()));
                        break;

                    case "0":
                        System.out.println("Thoát chương trình!");
                        return;

                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Sai kiểu dữ liệu");
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }
}
