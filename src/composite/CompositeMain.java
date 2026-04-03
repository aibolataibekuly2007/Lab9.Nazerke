package composite;

public class CompositeMain {
    public static void main(String[] args) {
        System.out.println("=== Corporate Structure System (Composite Pattern) ===\n");

        Employee ceo = new Employee("John Smith", "CEO", 250000);
        Employee cto = new Employee("Alice Johnson", "CTO", 180000);
        Employee cfo = new Employee("Robert Brown", "CFO", 180000);

        Employee devLead = new Employee("Mike Wilson", "Development Lead", 120000);
        Employee dev1 = new Employee("Sarah Davis", "Senior Developer", 95000);
        Employee dev2 = new Employee("Tom Anderson", "Developer", 75000);
        Employee dev3 = new Employee("Emily Chen", "Junior Developer", 55000);

        Employee qaLead = new Employee("Lisa Taylor", "QA Lead", 100000);
        Employee qa1 = new Employee("James Miller", "QA Engineer", 70000);
        Employee qa2 = new Employee("Maria Garcia", "QA Engineer", 70000);

        Employee hrLead = new Employee("David Clark", "HR Lead", 90000);
        Employee hr1 = new Employee("Jessica Lee", "HR Specialist", 60000);

        Employee financeLead = new Employee("Kevin White", "Finance Lead", 110000);
        Employee accountant = new Employee("Nancy Adams", "Accountant", 65000);

        Employee contractor = new Employee("Peter Parker", "Freelance Developer", 5000, true);

        Department engineering = new Department("Engineering");
        Department development = new Department("Development");
        Department qualityAssurance = new Department("Quality Assurance");

        development.addComponent(devLead);
        development.addComponent(dev1);
        development.addComponent(dev2);
        development.addComponent(dev3);
        development.addComponent(contractor);

        qualityAssurance.addComponent(qaLead);
        qualityAssurance.addComponent(qa1);
        qualityAssurance.addComponent(qa2);

        engineering.addComponent(development);
        engineering.addComponent(qualityAssurance);

        Department hr = new Department("Human Resources");
        hr.addComponent(hrLead);
        hr.addComponent(hr1);

        Department finance = new Department("Finance");
        finance.addComponent(financeLead);
        finance.addComponent(accountant);

        Department executive = new Department("Executive");
        executive.addComponent(ceo);
        executive.addComponent(cto);
        executive.addComponent(cfo);

        Department company = new Department("Company");
        company.addComponent(executive);
        company.addComponent(engineering);
        company.addComponent(hr);
        company.addComponent(finance);

        Company techCorp = new Company("TechCorp International", company);

        techCorp.displayOrganization();
        techCorp.showStatistics();

        System.out.println("\n=== Searching for Employee ===");
        Employee found = techCorp.findEmployee("Sarah Davis");
        if (found != null) {
            System.out.println("Found: " + found.getName() + " - " + found.getPosition() +
                    " (Salary: $" + found.getSalary() + ")");
        }

        techCorp.listAllEmployees();

        techCorp.increaseSalaries(10);
        techCorp.showStatistics();

        System.out.println("\n=== After Salary Increase ===");
        Employee updated = techCorp.findEmployee("Sarah Davis");
        if (updated != null) {
            System.out.println("Updated salary for Sarah Davis: $" + updated.getSalary());
        }
    }
}