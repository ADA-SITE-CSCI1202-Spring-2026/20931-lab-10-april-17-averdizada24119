import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

class Employee {
    private String firstName;
    private String lastName;
    private double salary;

    public Employee(String firstName, String lastName, double salary) {
        this.firstName = firstName;
        this.lastName  = lastName;
        this.salary    = salary;
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName;  }
    public double getSalary()    { return salary;    }
}

public class Mapping {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Alice",   "Johnson",  72000.00));
        employees.add(new Employee("Bob",     "Smith",    55000.50));
        employees.add(new Employee("Carol",   "Williams", 98000.75));
        employees.add(new Employee("David",   "Brown",    43000.00));
        employees.add(new Employee("Eva",     "Martinez", 61500.25));

        // lambda
        Function<Employee, String> formatCard =
            e -> String.format("Name: [%s, %s] - Salary: $%.2f",
                               e.getLastName(), e.getFirstName(), e.getSalary());

        // Method reference
        Function<Employee, Double> salaryPicker = Employee::getSalary;


        System.out.println("         EMPLOYEE CARDS & SALARIES      ");

        for (Employee emp : employees) {
            System.out.println(formatCard.apply(emp));
            System.out.println("  -> Extracted Salary : $" + salaryPicker.apply(emp));
            System.out.println("-----");
        }
    }
}
