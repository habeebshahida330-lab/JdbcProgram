import java.sql.*;
import java.util.Scanner;

class StudentRegistration {
    public static void main(String[] args) {

        String username = "root";
        String password = "admin@123";
        String url = "jdbc:mysql://localhost:3306/college";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connect!!!!");

            System.out.print("Enter student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter department: ");
            String dept = sc.nextLine();

            System.out.print("Enter email: ");
            String email = sc.nextLine();

            String query = "INSERT INTO students VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, dept);
            ps.setString(5, email);

            ps.executeUpdate();

            System.out.println("Student inserted successfully!");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("\nStudent Details:");

            while(rs.next()) {
                System.out.println(rs.getInt(1) + " " +
                        rs.getString(2) + " " +
                        rs.getInt(3) + " " +
                        rs.getString(4) + " " +
                        rs.getString(5));
            }

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}