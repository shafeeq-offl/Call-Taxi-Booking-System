import java.util.ArrayList;
import java.util.List;

public class Taxi {

    private Long taxiId;
    private Location currentLocation;
    private Integer freeTime;
    private Double totalEarnings;

    // to store the bookings for the respective taxi
    private List<Booking> bookings;

    public Taxi(Long taxiId) {
        this.taxiId = taxiId;
        this.currentLocation = Location.A;
        this.totalEarnings = 0.0;
        this.freeTime = 0;
        this.bookings = new ArrayList<>();
    }

    public Long getTaxiId() {
        return taxiId;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public Integer getFreeTime() {
        return freeTime;
    }

    public Double getTotalEarnings() {
        return totalEarnings;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public boolean isAvailable(Integer pickupTime) {
        return pickupTime >= freeTime;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        this.currentLocation = booking.getDropPoint();
        this.freeTime = booking.getDropTime();
        this.totalEarnings += booking.getFareAmount();
    }

    @Override
    public String toString() {
        return "Taxi{" +
                "taxiId=" + taxiId +
                ", currentLocation=" + currentLocation +
                ", freeTime=" + freeTime +
                ", totalEarnings=" + totalEarnings +
                ", bookings=" + bookings +
                '}';
    }
}