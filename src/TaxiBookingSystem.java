import java.util.Comparator;
import java.util.List;

public class TaxiBookingSystem {

    private List<Taxi> taxis;
    private FareCalculator fareCalculator;
    private Long nextBookingId;

    public TaxiBookingSystem(List<Taxi> taxis) {
        this.taxis = taxis;
        this.fareCalculator = new FareCalculator();
        this.nextBookingId = 1L;        // booking Id start from 1 to ....
    }

    /*
    When a customer books a taxi:
    A free taxi at the pickup point is allocated.
    If no free taxi is available, the nearest taxi is allocated.
    If two taxis are free at the same point, the one with lower earnings is allocated.
    Taxis only charge from the pickup point to the drop point.
    If no taxi is available, the booking is rejected.
    */
    private Taxi findAvailableTaxi(Location pickupPoint, int pickupTime) {
        return taxis
                .stream()
                .filter(taxi -> taxi.isAvailable(pickupTime))
                .min(Comparator
                        .comparingInt((Taxi taxi) -> Math.abs(taxi.getCurrentLocation().getValue() - pickupPoint.getValue()))
                        .thenComparingDouble(Taxi::getTotalEarnings)
                        .thenComparing(Taxi::getTaxiId)
                )
                .orElse(null);
    }

    public void bookTaxi(Long customerId, Location pickupPoint, Location dropPoint, int pickupTime) {
        Taxi taxi = findAvailableTaxi(pickupPoint, pickupTime);
        if (taxi == null) {
            System.out.println("No taxis are available!");
            System.out.println("Taxi cannot be allotted.");
            return;
        }
        int distance = fareCalculator.calculateDistance(pickupPoint, dropPoint);
        double fareAmount = fareCalculator.calculateFare(distance);
        int dropTime = fareCalculator.calculateDropTime(pickupPoint, dropPoint, pickupTime);

        // book the taxi
        Booking booking = new Booking(nextBookingId++, customerId, pickupPoint, dropPoint, pickupTime, dropTime, fareAmount);
        taxi.addBooking(booking);
        System.out.println("Taxi can be allotted");
        System.out.println("Taxi-" + taxi.getTaxiId() + " is allotted\n");
    }


    public void displayTaxiData() {

        for (Taxi taxi : taxis) {
            System.out.printf("\nTaxi-%d Total Earnings: Rs.%.1f%n", taxi.getTaxiId(), taxi.getTotalEarnings());
            System.out.printf(
                    "%-12s %-12s %-8s %-8s %-12s %-10s %-10s%n",
                    "BookingID",
                    "CustomerID",
                    "From",
                    "To",
                    "PickupTime",
                    "DropTime",
                    "Amount"
            );
            for (Booking booking : taxi.getBookings()) {
                System.out.printf(
                        "%-12d %-12d %-8s %-8s %-12d %-10d %-10.1f%n",
                        booking.getBookingId(),
                        booking.getCustomerId(),
                        booking.getPickupPoint(),
                        booking.getDropPoint(),
                        booking.getPickupTime(),
                        booking.getDropTime(),
                        booking.getFareAmount()
                );
            }
        }
    }
}
