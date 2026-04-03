import facade.HotelFacadeMain;
import composite.CompositeMain;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("MODULE 09 - STRUCTURAL PATTERNS");
        System.out.println("Facade | Composite");
        System.out.println("==========================================\n");

        System.out.println("=== PART 1: Facade Pattern (Hotel Management) ===\n");
        HotelFacadeMain.main(args);

        System.out.println("\n" + "=".repeat(80) + "\n");

        System.out.println("=== PART 2: Composite Pattern (Corporate Structure) ===\n");
        CompositeMain.main(args);
    }
}