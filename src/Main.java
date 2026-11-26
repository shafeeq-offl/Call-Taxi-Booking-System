import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Available Taxis
        Taxi taxi1 = new Taxi(1L);
        Taxi taxi2 = new Taxi(2L);
        Taxi taxi3 = new Taxi(3L);
        Taxi taxi4 = new Taxi(4L);
        Taxi taxi5 = new Taxi(5L);

        // List of taxis
        List<Taxi> taxis = Arrays.asList(taxi1, taxi2, taxi3, taxi4, taxi5);

        // Create Taxi Booking System
        TaxiBookingSystem taxiBookingSystem = new TaxiBookingSystem(taxis);

        // Input 1: A -> B at 9
        taxiBookingSystem.bookTaxi(1L, Location.A, Location.B, 9);

        // Input 2: B -> D at 9
        taxiBookingSystem.bookTaxi(2L, Location.B, Location.D, 9);

        // Input 3: B -> C at 12
        taxiBookingSystem.bookTaxi(3L, Location.B, Location.C, 12);

        // Display taxi details
        taxiBookingSystem.displayTaxiData();
    }
}