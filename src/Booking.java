public class Booking {

    private Long bookingId;
    private Long customerId;
    private Location pickupPoint;
    private Location dropPoint;
    private Integer pickupTime;
    private Integer dropTime;
    private Double fareAmount;

    public Booking() {}

    public Booking(Long bookingId, Long customerId, Location pickupPoint, Location dropPoint, Integer pickupTime, Integer dropTime, Double fareAmount) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.pickupPoint = pickupPoint;
        this.dropPoint = dropPoint;
        this.pickupTime = pickupTime;
        this.dropTime = dropTime;
        this.fareAmount = fareAmount;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public Location getPickupPoint() {
        return pickupPoint;
    }

    public Location getDropPoint() {
        return dropPoint;
    }

    public Integer getPickupTime() {
        return pickupTime;
    }

    public Integer getDropTime() {
        return dropTime;
    }

    public Double getFareAmount() {
        return fareAmount;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", customerId=" + customerId +
                ", pickupPoint=" + pickupPoint +
                ", dropPoint=" + dropPoint +
                ", pickupTime=" + pickupTime +
                ", dropTime=" + dropTime +
                ", fareAmount=" + fareAmount +
                '}';
    }
}
