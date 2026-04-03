package facade;

import java.util.Random;

public class TaxiService {
    private Random random;

    public TaxiService() {
        random = new Random();
    }

    public String orderTaxi(String pickupLocation, String destination) {
        String taxiId = "TAXI" + random.nextInt(10000);
        int eta = 5 + random.nextInt(15);

        System.out.println("  Taxi ordered from " + pickupLocation + " to " + destination);
        System.out.println("  Taxi ID: " + taxiId);
        System.out.println("  Estimated arrival: " + eta + " minutes");

        return taxiId;
    }

    public void cancelTaxi(String taxiId) {
        System.out.println("  Taxi " + taxiId + " cancelled");
    }
}