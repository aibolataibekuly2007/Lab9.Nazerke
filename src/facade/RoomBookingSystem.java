package facade;

import java.util.HashMap;
import java.util.Map;

public class RoomBookingSystem {
    private Map<Integer, Boolean> rooms;
    private Map<Integer, String> bookings;

    public RoomBookingSystem() {
        rooms = new HashMap<>();
        bookings = new HashMap<>();

        rooms.put(101, true);
        rooms.put(102, true);
        rooms.put(201, true);
        rooms.put(202, true);
        rooms.put(301, true);
        rooms.put(302, true);
    }

    public boolean checkAvailability(int roomNumber) {
        return rooms.getOrDefault(roomNumber, false);
    }

    public String bookRoom(int roomNumber, String guestName) {
        if (checkAvailability(roomNumber)) {
            rooms.put(roomNumber, false);
            String bookingId = "B" + System.currentTimeMillis() + roomNumber;
            bookings.put(roomNumber, bookingId);
            System.out.println("  Room " + roomNumber + " booked for " + guestName);
            System.out.println("  Booking ID: " + bookingId);
            return bookingId;
        } else {
            System.out.println("  Room " + roomNumber + " is not available");
            return null;
        }
    }

    public void cancelBooking(int roomNumber) {
        if (bookings.containsKey(roomNumber)) {
            rooms.put(roomNumber, true);
            bookings.remove(roomNumber);
            System.out.println("  Booking for room " + roomNumber + " cancelled");
        } else {
            System.out.println("  No booking found for room " + roomNumber);
        }
    }

    public void showAvailableRooms() {
        System.out.println("\nAvailable rooms:");
        for (Map.Entry<Integer, Boolean> entry : rooms.entrySet()) {
            if (entry.getValue()) {
                System.out.println("  Room " + entry.getKey());
            }
        }
    }
}