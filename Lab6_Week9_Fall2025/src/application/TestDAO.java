package application;

import java.util.List;

public class TestDAO {
    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // Insert one employee
        Employee emp = new Employee(0, "John", "Smith", "john.smith@email.com", "Software Engineer", "6500", "555-1234", "IT Department");
        dao.insertEmployee(emp);

        // Read and display all employees
        List<Employee> employees = dao.getAllEmployees();
        for (Employee e : employees) {
            System.out.println(e.getId() + " - " + e.getFirstname() + " " + e.getLastname() +
                    " | " + e.getEmail() + " | " + e.getPosition() + " | " + e.getSalary() + " | " + e.getPhone() + " | " + e.getDepartment());
        }
    }
}
