import java.sql.*;
import java.util.Scanner;
public class OrderManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college", "root", "admin@123");
            while (true) {
                System.out.println("\n1.Insert 2.Display 3.Search ID 4.Customer 5.Update Status 6.Pending 7.Delete 8.Exit");
                int ch = sc.nextInt();
                sc.nextLine();
                if (ch == 1) {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Customer: ");
                    String name = sc.nextLine();
                    System.out.print("Product: ");
                    String product = sc.nextLine();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Status: ");
                    String status = sc.nextLine();
                    PreparedStatement ps = con.prepareStatement("INSERT INTO orders VALUES(?,?,?,?,?,?)");
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, product);
                    ps.setInt(4, qty);
                    ps.setDouble(5, amount);
                    ps.setString(6, status);
                    ps.executeUpdate();
                    System.out.println("Order inserted.");
                }
                else if (ch == 2 || ch == 6) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(ch == 2 ? "SELECT * FROM orders" :
                            "SELECT * FROM orders WHERE order_status='Pending'");
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getString(3) + " " + rs.getInt(4) + " " +
                                rs.getDouble(5) + " " + rs.getString(6));
                }
                else if (ch == 3 || ch == 4) {
                    System.out.print(ch == 3 ? "Order ID: " : "Customer name: ");
                    String value = sc.nextLine();
                    PreparedStatement ps = con.prepareStatement(ch == 3 ?
                            "SELECT * FROM orders WHERE order_id=?" :
                            "SELECT * FROM orders WHERE customer_name=?");
                    ps.setString(1, value);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        do {
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                    rs.getString(3) + " " + rs.getInt(4) + " " +
                                    rs.getDouble(5) + " " + rs.getString(6));
                        } while (rs.next());
                    } else System.out.println("Order not found.");
                }
                else if (ch == 5) {
                    System.out.print("Order ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New status: ");
                    String status = sc.nextLine();
                    PreparedStatement ps = con.prepareStatement(
                            "UPDATE orders SET order_status=? WHERE order_id=?");
                    ps.setString(1, status);
                    ps.setInt(2, id);
                    if (ps.executeUpdate() > 0) System.out.println("Status updated.");
                    else System.out.println("Order not found.");
                }
                else if (ch == 7) {
                    System.out.print("Cancelled order ID: ");
                    int id = sc.nextInt();
                    PreparedStatement ps = con.prepareStatement(
                            "DELETE FROM orders WHERE order_id=? AND order_status='Cancelled'");
                    ps.setInt(1, id);
                    if (ps.executeUpdate() > 0) System.out.println("Order deleted.");
                    else System.out.println("Cancelled order not found.");
                }

                else if (ch == 8) {
                    con.close();
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}