import java.util.List;
import java.util.ArrayList;

class Employee {
    private String name;
    private double salary;
    private List<Employee> subordinates;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
        this.subordinates = new ArrayList<>();
    }

    public void addSubordinate(Employee e) {
        subordinates.add(e);
    }

    public double getSalary() {
        return salary;
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    public String getName() {
        return name;
    }
}

class Organization {
    public double calculateTotalSalary(Employee manager) {
        if (manager.getSubordinates().isEmpty()) {
            return manager.getSalary();
        }
        return calculateTotalSalary(manager.getSubordinates().removeFirst()) + calculateTotalSalary(manager);
    }
}