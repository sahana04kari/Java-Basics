class Employee {
    String name;
    int id;
    double basicSalary;
    static String companyName = "Tech Corp";

    Employee(String name, int id, double basicSalary) {
        this.name = name;
        this.id = id;
        this.basicSalary = basicSalary;
    }

    double calculateGrossSalary() {
        double allowances = 0.2 * basicSalary; // 20% allowances
        return basicSalary + allowances;
    }
}

public class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Alice", 101, 50000);
        System.out.println("Gross Salary of " + emp1.name + ": " + emp1.calculateGrossSalary());
    }
}
