package composite;

public class Company {
    private String name;
    private Department rootDepartment;

    public Company(String name, Department rootDepartment) {
        this.name = name;
        this.rootDepartment = rootDepartment;
    }

    public void displayOrganization() {
        System.out.println("\n=== " + name + " Organization Structure ===");
        rootDepartment.display(0);
    }

    public void showStatistics() {
        System.out.println("\n=== " + name + " Statistics ===");
        System.out.println("Total Employees: " + rootDepartment.getTotalEmployees());
        System.out.printf("Total Budget: $%.2f\n", rootDepartment.getTotalBudget());
        System.out.printf("Average Salary: $%.2f\n",
                rootDepartment.getTotalBudget() / rootDepartment.getTotalEmployees());
    }

    public Employee findEmployee(String name) {
        return rootDepartment.findEmployee(name);
    }

    public void increaseSalaries(double percentage) {
        rootDepartment.increaseSalaries(percentage);
        System.out.println("\nSalaries increased by " + percentage + "%");
    }

    public void listAllEmployees() {
        System.out.println("\n=== All Employees ===");
        for (Employee emp : rootDepartment.getAllEmployees()) {
            System.out.println("  " + emp.getName() + " - " + emp.getPosition() +
                    " (Salary: $" + emp.getSalary() + ")" +
                    (emp.isContractor() ? " [Contractor]" : ""));
        }
    }
}