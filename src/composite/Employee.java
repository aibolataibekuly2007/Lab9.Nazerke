package composite;

public class Employee extends OrganizationComponent {
    private String position;
    private double salary;
    private boolean isContractor;

    public Employee(String name, String position, double salary) {
        super(name);
        this.position = position;
        this.salary = salary;
        this.isContractor = false;
    }

    public Employee(String name, String position, double salary, boolean isContractor) {
        super(name);
        this.position = position;
        this.salary = salary;
        this.isContractor = isContractor;
    }

    @Override
    public void display(int depth) {
        String indent = getIndent(depth);
        String type = isContractor ? " [Contractor]" : "";
        System.out.println(indent + "👤 " + name + " - " + position +
                " (Salary: $" + salary + ")" + type);
    }

    @Override
    public double getTotalBudget() {
        return isContractor ? 0 : salary;
    }

    @Override
    public int getTotalEmployees() {
        return 1;
    }

    @Override
    public Employee findEmployee(String name) {
        if (this.name.equalsIgnoreCase(name)) {
            return this;
        }
        return null;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public String getPosition() {
        return position;
    }

    public boolean isContractor() {
        return isContractor;
    }
}