package facade;

import java.util.List;

public class HotelFacade {
    private RoomBookingSystem roomBooking;
    private RestaurantSystem restaurant;
    private EventManagementSystem eventManagement;
    private CleaningService cleaning;
    private TaxiService taxi;

    public HotelFacade() {
        this.roomBooking = new RoomBookingSystem();
        this.restaurant = new RestaurantSystem();
        this.eventManagement = new EventManagementSystem();
        this.cleaning = new CleaningService();
        this.taxi = new TaxiService();
    }

    public String bookRoomWithServices(int roomNumber, String guestName,
                                       List<String> dishes, boolean needCleaning) {
        System.out.println("\n=== Booking Room with Services ===");

        String bookingId = roomBooking.bookRoom(roomNumber, guestName);
        if (bookingId == null) {
            return null;
        }

        if (dishes != null && !dishes.isEmpty()) {
            System.out.println("\n--- Ordering Food ---");
            String tableName = "Table 1 (2 seats)";
            restaurant.bookTable(tableName, guestName, 2);
            restaurant.orderFood(tableName, dishes);
        }

        if (needCleaning) {
            System.out.println("\n--- Scheduling Cleaning ---");
            cleaning.scheduleCleaning(roomNumber, "10:00 AM");
        }

        return bookingId;
    }

    public String organizeEventWithRooms(String hallName, String eventName,
                                         int attendees, List<Integer> roomNumbers,
                                         List<String> equipmentList) {
        System.out.println("\n=== Organizing Event with Rooms ===");

        boolean hallBooked = eventManagement.bookHall(hallName, eventName, attendees);
        if (!hallBooked) {
            return null;
        }

        if (equipmentList != null) {
            System.out.println("\n--- Booking Equipment ---");
            for (String equipment : equipmentList) {
                eventManagement.bookEquipment(equipment);
            }
        }

        if (roomNumbers != null) {
            System.out.println("\n--- Booking Rooms for Participants ---");
            for (int roomNumber : roomNumbers) {
                roomBooking.bookRoom(roomNumber, "Event Participant");
            }
        }

        return "Event ID for " + eventName;
    }

    public String bookRestaurantTableWithTaxi(String tableName, String guestName,
                                              int guests, String pickupLocation) {
        System.out.println("\n=== Booking Restaurant Table with Taxi ===");

        boolean tableBooked = restaurant.bookTable(tableName, guestName, guests);
        if (!tableBooked) {
            return null;
        }

        String taxiId = taxi.orderTaxi(pickupLocation, "Hotel Restaurant");

        return taxiId;
    }

    public void cancelRoomBooking(int roomNumber) {
        System.out.println("\n=== Cancelling Room Booking ===");
        roomBooking.cancelBooking(roomNumber);
    }

    public void requestCleaning(int roomNumber) {
        System.out.println("\n=== Requesting Immediate Cleaning ===");
        cleaning.requestImmediateCleaning(roomNumber);
    }

    public void showHotelStatus() {
        System.out.println("\n=== Hotel Status ===");
        roomBooking.showAvailableRooms();
        restaurant.showAvailableTables();
        eventManagement.showAvailableHalls();
        eventManagement.showAvailableEquipment();
        cleaning.showCleaningStatus();
    }
}