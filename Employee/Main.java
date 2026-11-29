public class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // Creating Employee objects
        Employee e1 = new Employee(
            101, "Ravi", "Developer", 30000, "IT"
        );

        Employee e2 = new Employee(
            102, "Priya", "Tester", 25000, "Testing"
        );

        Employee e3 = new Employee(
            103, "Arun", "Manager", 50000, "HR"
        );

        // INSERT employees
        dao.insertEmployee(e1);
        dao.insertEmployee(e2);
        dao.insertEmployee(e3);

        // SEARCH employee
        dao.searchEmployee(101);

        // UPDATE salary using employee ID and new salary
        dao.updateSalary(101, 40000);

        // UPDATE salary using percentage increment
        dao.updateSalary(102, 10, true);

        // Display updated employee details
        System.out.println("\nAfter Salary Updates:");

        dao.searchEmployee(101);
        dao.searchEmployee(102);
    }
}