package facade;

import java.util.HashMap;
import java.util.Map;

public class EventManagementSystem {
    private Map<String, Boolean> halls;
    private Map<String, Boolean> equipment;
    private Map<String, String> events;

    public EventManagementSystem() {
        halls = new HashMap<>();
        equipment = new HashMap<>();
        events = new HashMap<>();

        halls.put("Conference Hall A", true);
        halls.put("Conference Hall B", true);
        halls.put("Banquet Hall", true);

        equipment.put("Projector", true);
        equipment.put("Sound System", true);
        equipment.put("Stage Lighting", true);
        equipment.put("Microphones (4)", true);
        equipment.put("Whiteboard", true);
    }

    public boolean bookHall(String hallName, String eventName, int attendees) {
        if (halls.getOrDefault(hallName, false)) {
            halls.put(hallName, false);
            String eventId = "E" + System.currentTimeMillis();
            events.put(eventId, hallName + " - " + eventName);
            System.out.println("  Hall " + hallName + " booked for event: " + eventName);
            System.out.println("  Expected attendees: " + attendees);
            System.out.println("  Event ID: " + eventId);
            return true;
        } else {
            System.out.println("  Hall " + hallName + " is not available");
            return false;
        }
    }

    public void bookEquipment(String equipmentName) {
        if (equipment.getOrDefault(equipmentName, false)) {
            equipment.put(equipmentName, false);
            System.out.println("  Equipment booked: " + equipmentName);
        } else {
            System.out.println("  Equipment " + equipmentName + " is not available");
        }
    }

    public void cancelEvent(String eventId) {
        if (events.containsKey(eventId)) {
            String hallName = events.get(eventId).split(" - ")[0];
            halls.put(hallName, true);
            events.remove(eventId);
            System.out.println("  Event " + eventId + " cancelled");
        }
    }

    public void showAvailableHalls() {
        System.out.println("\nAvailable halls:");
        for (Map.Entry<String, Boolean> entry : halls.entrySet()) {
            if (entry.getValue()) {
                System.out.println("  " + entry.getKey());
            }
        }
    }

    public void showAvailableEquipment() {
        System.out.println("\nAvailable equipment:");
        for (Map.Entry<String, Boolean> entry : equipment.entrySet()) {
            if (entry.getValue()) {
                System.out.println("  " + entry.getKey());
            }
        }
    }
}