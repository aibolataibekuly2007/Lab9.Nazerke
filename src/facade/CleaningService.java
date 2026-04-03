package facade;

import java.util.ArrayList;
import java.util.List;

public class CleaningService {
    private List<String> cleaningSchedule;
    private List<String> completedCleanings;

    public CleaningService() {
        cleaningSchedule = new ArrayList<>();
        completedCleanings = new ArrayList<>();
    }

    public void scheduleCleaning(int roomNumber, String time) {
        String schedule = "Room " + roomNumber + " at " + time;
        cleaningSchedule.add(schedule);
        System.out.println("  Cleaning scheduled for " + schedule);
    }

    public void performCleaning(int roomNumber) {
        String cleaning = "Room " + roomNumber;
        if (cleaningSchedule.contains(cleaning + " at")) {
            cleaningSchedule.removeIf(s -> s.startsWith(cleaning));
            completedCleanings.add(cleaning + " - Completed: " + java.time.LocalDateTime.now());
            System.out.println("  Cleaning performed for " + cleaning);
        } else {
            System.out.println("  No cleaning scheduled for " + cleaning);
        }
    }

    public void requestImmediateCleaning(int roomNumber) {
        System.out.println("  Immediate cleaning requested for Room " + roomNumber);
        System.out.println("  Cleaning staff dispatched!");
        completedCleanings.add("Room " + roomNumber + " - Emergency cleaning: " + java.time.LocalDateTime.now());
    }

    public void showCleaningStatus() {
        System.out.println("\nCleaning Schedule:");
        for (String schedule : cleaningSchedule) {
            System.out.println("  Pending: " + schedule);
        }
        System.out.println("\nCompleted Cleanings:");
        for (String completed : completedCleanings) {
            System.out.println("  " + completed);
        }
    }
}