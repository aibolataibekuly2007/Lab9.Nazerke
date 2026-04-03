package facade;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class HotelFacadeMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HotelFacade hotel = new HotelFacade();

        System.out.println("=== Hotel Management System (Facade Pattern) ===\n");

        while (true) {
            System.out.println("\nSelect scenario:");
            System.out.println("1. Book room with restaurant and cleaning services");
            System.out.println("2. Organize event with rooms and equipment");
            System.out.println("3. Book restaurant table with taxi");
            System.out.println("4. Cancel room booking");
            System.out.println("5. Request immediate cleaning");
            System.out.println("6. Show hotel status");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter room number: ");
                    int roomNum = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter guest name: ");
                    String guest = scanner.nextLine();
                    System.out.print("Order food? (yes/no): ");
                    String orderFood = scanner.nextLine();
                    if (orderFood.equalsIgnoreCase("yes")) {
                        System.out.print("Enter dishes (comma separated): ");
                        String dishesStr = scanner.nextLine();
                        List<String> dishes = Arrays.asList(dishesStr.split(","));
                        System.out.print("Need cleaning? (yes/no): ");
                        boolean needClean = scanner.nextLine().equalsIgnoreCase("yes");
                        hotel.bookRoomWithServices(roomNum, guest, dishes, needClean);
                    } else {
                        hotel.bookRoomWithServices(roomNum, guest, null, false);
                    }
                    break;

                case 2:
                    System.out.print("Enter hall name: ");
                    String hall = scanner.nextLine();
                    System.out.print("Enter event name: ");
                    String eventName = scanner.nextLine();
                    System.out.print("Enter number of attendees: ");
                    int attendees = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter room numbers for participants (comma separated, or press Enter): ");
                    String roomsStr = scanner.nextLine();
                    List<Integer> rooms = new ArrayList<>();
                    if (!roomsStr.isEmpty()) {
                        for (String r : roomsStr.split(",")) {
                            rooms.add(Integer.parseInt(r.trim()));
                        }
                    }
                    System.out.print("Enter equipment needed (comma separated, or press Enter): ");
                    String equipStr = scanner.nextLine();
                    List<String> equipment = new ArrayList<>();
                    if (!equipStr.isEmpty()) {
                        equipment = Arrays.asList(equipStr.split(","));
                    }
                    hotel.organizeEventWithRooms(hall, eventName, attendees, rooms, equipment);
                    break;

                case 3:
                    System.out.print("Enter table name: ");
                    String table = scanner.nextLine();
                    System.out.print("Enter guest name: ");
                    String guestName = scanner.nextLine();
                    System.out.print("Enter number of guests: ");
                    int numGuests = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter pickup location: ");
                    String pickup = scanner.nextLine();
                    hotel.bookRestaurantTableWithTaxi(table, guestName, numGuests, pickup);
                    break;

                case 4:
                    System.out.print("Enter room number to cancel: ");
                    int cancelRoom = scanner.nextInt();
                    scanner.nextLine();
                    hotel.cancelRoomBooking(cancelRoom);
                    break;

                case 5:
                    System.out.print("Enter room number for cleaning: ");
                    int cleanRoom = scanner.nextInt();
                    scanner.nextLine();
                    hotel.requestCleaning(cleanRoom);
                    break;

                case 6:
                    hotel.showHotelStatus();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}