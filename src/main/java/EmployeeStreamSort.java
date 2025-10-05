import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeStreamSort {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("John Smith", 28, "IT", 85000.0));
        employees.add(new Employee("Alice Johnson", 35, "HR", 65000.0));
        employees.add(new Employee("Robert Brown", 42, "Finance", 105000.0));
        employees.add(new Employee("Emma Davis", 30, "IT", 95000.0));
        employees.add(new Employee("Michael Wilson", 25, "Marketing", 55000.0));

        System.out.println("Original list:");
        employees.forEach(System.out::println);

        List<Employee> sortedEmployees = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .toList();

        System.out.println("\nSorted list by salary (ascending):");
        sortedEmployees.forEach(System.out::println);
    }
}
