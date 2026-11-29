import java.sql.*;

public class EmployeeDAO {

    // INSERT employee
    public void insertEmployee(Employee e) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Employee inserted successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // SEARCH employee using ID
    public void searchEmployee(int employeeId) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM employees WHERE employeeId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nEmployee Details");

                System.out.println("ID: " +
                    rs.getInt("employeeId"));

                System.out.println("Name: " +
                    rs.getString("employeeName"));

                System.out.println("Designation: " +
                    rs.getString("designation"));

                System.out.println("Salary: " +
                    rs.getDouble("salary"));

                System.out.println("Department: " +
                    rs.getString("department"));

            } else {
                System.out.println("Employee not found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // METHOD OVERLOADING - 1
    // Update salary using employee ID and new salary
    public void updateSalary(int employeeId, double newSalary) {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                "UPDATE employees SET salary = ? WHERE employeeId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Employee not found!");
            }

            ps.close();
            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // METHOD OVERLOADING - 2
    // Update salary using percentage increment
    public void updateSalary(int employeeId, double percentage,
                             boolean increment) {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                "UPDATE employees SET salary = salary + (salary * ? / 100) WHERE employeeId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, percentage);
            ps.setInt(2, employeeId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Salary incremented successfully!");
            } else {
                System.out.println("Employee not found!");
            }

            ps.close();
            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}