package application;

public class Employee {
    private int id;
    private String firstname;
    private String lastname;
    private String email;
    private String position;
    private String salary;
    private String phone;
    private String department;

    // Constructor
    public Employee(int id, String firstname, String lastname, String email, String position, String salary, String phone, String department) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.position = position;
        this.salary = salary;
        this.phone = phone;
        this.department = department;
    }

    // Getters
    public int getId() { return id; }
    public String getFirstname() { return firstname; }
    public String getLastname() { return lastname; }
    public String getEmail() { return email; }
    public String getPosition() { return position; }
    public String getSalary() { return salary; }
    public String getPhone() { return phone; }
    public String getDepartment() { return department; }
}
