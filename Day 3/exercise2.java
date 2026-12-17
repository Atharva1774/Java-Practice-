class Employee {
    int employeeId;
    String name;
    double salary;

    void displayDetails() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class exercise2 {
    public static void main(String[] args) {
        Employee employee1 = new Employee();
        employee1.employeeId = 101;
        employee1.name = "Maya";
        employee1.salary = 35000;

        Employee employee2 = new Employee();
        employee2.employeeId = 102;
        employee2.name = "Arjun";
        employee2.salary = 42000;

        employee1.displayDetails();
        employee2.displayDetails();
    }
}
