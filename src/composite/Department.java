package composite;

import java.util.ArrayList;
import java.util.List;

public class Department extends OrganizationComponent {
    private List<OrganizationComponent> components;

    public Department(String name) {
        super(name);
        this.components = new ArrayList<>();
    }

    public void addComponent(OrganizationComponent component) {
        components.add(component);
    }

    public void removeComponent(OrganizationComponent component) {
        components.remove(component);
    }

    public List<OrganizationComponent> getComponents() {
        return components;
    }

    @Override
    public void display(int depth) {
        String indent = getIndent(depth);
        System.out.println(indent + "📁 " + name + " Department");

        for (OrganizationComponent component : components) {
            component.display(depth + 1);
        }
    }

    @Override
    public double getTotalBudget() {
        double total = 0;
        for (OrganizationComponent component : components) {
            total += component.getTotalBudget();
        }
        return total;
    }

    @Override
    public int getTotalEmployees() {
        int total = 0;
        for (OrganizationComponent component : components) {
            total += component.getTotalEmployees();
        }
        return total;
    }

    @Override
    public Employee findEmployee(String name) {
        for (OrganizationComponent component : components) {
            Employee employee = component.findEmployee(name);
            if (employee != null) {
                return employee;
            }
        }
        return null;
    }

    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        for (OrganizationComponent component : components) {
            if (component instanceof Employee) {
                employees.add((Employee) component);
            } else if (component instanceof Department) {
                employees.addAll(((Department) component).getAllEmployees());
            }
        }
        return employees;
    }

    public void increaseSalaries(double percentage) {
        for (OrganizationComponent component : components) {
            if (component instanceof Employee) {
                Employee emp = (Employee) component;
                if (!emp.isContractor()) {
                    double newSalary = emp.getSalary() * (1 + percentage / 100);
                    emp.setSalary(newSalary);
                }
            } else if (component instanceof Department) {
                ((Department) component).increaseSalaries(percentage);
            }
        }
    }
}