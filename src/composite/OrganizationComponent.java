package composite;

public abstract class OrganizationComponent {
    protected String name;

    public OrganizationComponent(String name) {
        this.name = name;
    }

    public abstract void display(int depth);
    public abstract double getTotalBudget();
    public abstract int getTotalEmployees();
    public abstract Employee findEmployee(String name);

    public String getName() {
        return name;
    }

    protected String getIndent(int depth) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }
}