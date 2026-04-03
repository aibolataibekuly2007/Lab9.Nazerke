package facade;

import java.util.ArrayList;
import java.util.List;

public class RestaurantSystem {
    private List<String> tables;
    private List<String> reservations;

    public RestaurantSystem() {
        tables = new ArrayList<>();
        reservations = new ArrayList<>();

        tables.add("Table 1 (2 seats)");
        tables.add("Table 2 (2 seats)");
        tables.add("Table 3 (4 seats)");
        tables.add("Table 4 (4 seats)");
        tables.add("Table 5 (6 seats)");
        tables.add("Table 6 (8 seats)");
    }

    public boolean bookTable(String tableName, String guestName, int guests) {
        if (tables.contains(tableName) && !reservations.contains(tableName)) {
            reservations.add(tableName);
            System.out.println("  Table " + tableName + " booked for " + guestName +
                    " (" + guests + " guests)");
            return true;
        } else {
            System.out.println("  Table " + tableName + " is not available");
            return false;
        }
    }

    public void orderFood(String tableName, List<String> dishes) {
        System.out.println("  Order for " + tableName + ":");
        for (String dish : dishes) {
            System.out.println("    - " + dish);
        }
    }

    public void cancelTableBooking(String tableName) {
        if (reservations.contains(tableName)) {
            reservations.remove(tableName);
            System.out.println("  Table " + tableName + " booking cancelled");
        }
    }

    public void showAvailableTables() {
        System.out.println("\nAvailable tables:");
        for (String table : tables) {
            if (!reservations.contains(table)) {
                System.out.println("  " + table);
            }
        }
    }
}