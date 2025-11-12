package application;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    // Insert new employee record
    public void insertEmployee(Employee emp) {
        String sql = "INSERT INTO employee (firstname, lastname, email, position, salary, phone, department) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, emp.getFirstname());
            stmt.setString(2, emp.getLastname());
            stmt.setString(3, emp.getEmail());
            stmt.setString(4, emp.getPosition());
            stmt.setString(5, emp.getSalary());
            stmt.setString(6, emp.getPhone());
            stmt.setString(7, emp.getDepartment());

            stmt.executeUpdate();
            System.out.println("✅ Employee inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Read all employees
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employee";

        try (Connection conn = DBConnection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Employee emp = new Employee(
                    rs.getInt("id"),
                    rs.getString("firstname"),
                    rs.getString("lastname"),
                    rs.getString("email"),
                    rs.getString("position"),
                    rs.getString("salary"),
                    rs.getString("phone"),
                    rs.getString("department")
                );
                list.add(emp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
