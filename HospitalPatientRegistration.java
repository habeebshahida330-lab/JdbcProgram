import java.sql.*;
import java.util.Scanner;

public class HospitalPatientRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college", "root", "admin@123");

            while (true) {
                System.out.println("\n1.Register 2.Display 3.Search ID 4.Disease 5.Update Doctor 6.Delete 7.Doctor Patients 8.Exit");
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Disease: ");
                    String disease = sc.nextLine();
                    System.out.print("Doctor: ");
                    String doctor = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement("INSERT INTO patients VALUES(?,?,?,?,?)");
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setInt(3, age);
                    ps.setString(4, disease);
                    ps.setString(5, doctor);
                    ps.executeUpdate();
                    System.out.println("Patient registered.");
                }

                else if (ch == 2 || ch == 4 || ch == 7) {
                    String q = ch == 2 ? "SELECT * FROM patients" :
                            ch == 4 ? "SELECT * FROM patients WHERE disease=?" :
                            "SELECT * FROM patients WHERE doctor_name=?";

                    if (ch != 2) {
                        System.out.print(ch == 4 ? "Disease: " : "Doctor: ");
                        String value = sc.nextLine();
                        PreparedStatement ps = con.prepareStatement(q);
                        ps.setString(1, value);
                        ResultSet rs = ps.executeQuery();
                        while (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                                    " " + rs.getInt(3) + " " + rs.getString(4) + " " + rs.getString(5));
                    } else {
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(q);
                        while (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                                    " " + rs.getInt(3) + " " + rs.getString(4) + " " + rs.getString(5));
                    }
                }

                else if (ch == 3) {
                    System.out.print("Patient ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement("SELECT * FROM patients WHERE patient_id=?");
                    ps.setInt(1, id);
                    ResultSet rs = ps.executeQuery();

                    if (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                                " " + rs.getInt(3) + " " + rs.getString(4) + " " + rs.getString(5));
                    else System.out.println("Patient not found.");
                }

                else if (ch == 5) {
                    System.out.print("Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New doctor: ");
                    String doctor = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                            "UPDATE patients SET doctor_name=? WHERE patient_id=?");
                    ps.setString(1, doctor);
                    ps.setInt(2, id);
                    if (ps.executeUpdate() > 0) System.out.println("Doctor updated.");
                    else System.out.println("Patient not found.");
                }

                else if (ch == 6) {
                    System.out.print("Patient ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement("DELETE FROM patients WHERE patient_id=?");
                    ps.setInt(1, id);
                    if (ps.executeUpdate() > 0) System.out.println("Patient deleted.");
                    else System.out.println("Patient not found.");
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