public class FareCalculator {

    public int calculateDistance(Location pickupPoint, Location dropPoint) {
        return Math.abs(pickupPoint.getValue() - dropPoint.getValue());
    }

    public double calculateFare(int distance) {
        // Minimum Rs.100 for the first 5 km
        double fare = 100.0;
        if (distance > 5) {
            // Rs.10 per km thereafter
            fare += (distance - 5) * 10.0;
        }
        return fare;
    }

    public int calculateDropTime(Location pickupPoint, Location dropPoint, int pickupTime) {
        int distance = calculateDistance(pickupPoint, dropPoint);
        int travelTime = distance / 15;
        int dropTime = pickupTime + travelTime;
        return dropTime;
    }
}
