import java.sql.*;
import java.util.Scanner;

public class EmpDetails {

    static String url = "jdbc:mysql://localhost:3306/mits";
    static String user = "root";
    static String password = "2005";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        EmpDetails emp = new EmpDetails();

        while (true) {
            System.out.println("\n------ EMPLOYEE MANAGEMENT SYSTEM ------");
            System.out.println("1. Add Employee");
            System.out.println("2. Delete Employee");
            System.out.println("3. Update Salary");
            System.out.println("4. Display Employees");
            System.out.println("5. Display Column Details");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    emp.addEmployee();
                    break;

                case 2:
                    emp.deleteEmployee();
                    break;

                case 3:
                    emp.updateSalary();
                    break;

                case 4:
                    emp.displayEmployees();
                    break;

                case 5:
                    emp.displayColumnDetails();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // Add Employee
    public void addEmployee() {

        String query =
                "insert into emp5(empid, empname, jobrole, hiredate, salart) VALUES(?,?,?,?,?)";

        try (Connection conn =
                     DriverManager.getConnection(url, user, password);
             PreparedStatement ps =
                     conn.prepareStatement(query)) {

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Job Role: ");
            String role = sc.nextLine();

            System.out.print("Enter Hire Date (yyyy-mm-dd): ");
            String dateStr = sc.nextLine();
            Date hireDate = Date.valueOf(dateStr);

            System.out.print("Enter Salary: ");
            int salart = sc.nextInt();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, role);
            ps.setDate(4, hireDate);
            ps.setInt(5, salart);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Added Successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Employee
    public void deleteEmployee() {

        String query = "DELETE FROM emp5 WHERE empid=?";

        try (Connection conn =
                     DriverManager.getConnection(url, user, password);
             PreparedStatement ps =
                     conn.prepareStatement(query)) {

            System.out.print("Enter Employee ID to Delete: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Deleted Successfully");
            else
                System.out.println("Employee Not Found");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Salary
    public void updateSalary() {

        String query = "UPDATE emp5 SET salart=? WHERE empid=?";

        try (Connection conn =
                     DriverManager.getConnection(url, user, password);
             PreparedStatement ps =
                     conn.prepareStatement(query)) {

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            int salart = sc.nextInt();

            ps.setInt(1, salart);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Salary Updated Successfully");
            else
                System.out.println("Employee Not Found");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Display Employees
    public void displayEmployees() {

        String query = "SELECT * FROM emp5";

        try (Connection conn =
                     DriverManager.getConnection(url, user, password);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\nEMPLOYEE DETAILS");
            System.out.println("------------------------------------------------------------------------");
            System.out.printf("%-10s %-15s %-15s %-15s %-10s%n",
                    "ID", "NAME", "JOB ROLE", "HIREDATE", "SALARY");
            System.out.println("------------------------------------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-10d %-15s %-15s %-15s %-10d%n",
                        rs.getInt("empid"),
                        rs.getString("empname"),
                        rs.getString("jobrole"),
                        rs.getDate("hiredate"),
                        rs.getInt("salart"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Display Column Details
    public void displayColumnDetails() {

        String query = "SELECT * FROM emp5";

        try (Connection conn =
                     DriverManager.getConnection(url, user, password);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            ResultSetMetaData md = rs.getMetaData();

            int count = md.getColumnCount();

            System.out.println("\nCOLUMN DETAILS");
            System.out.println("--------------------------------");

            for (int i = 1; i <= count; i++) {

                System.out.println("Column Name : " + md.getColumnName(i));
                System.out.println("Data Type   : " + md.getColumnTypeName(i));
                System.out.println("Column Size : " + md.getColumnDisplaySize(i));
                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}