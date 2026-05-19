import java.util.Date;

public class Booking {
    private int bookingId;
    private Date bookingDate;
    private String status;
    private FitnessClass fitnessClass; // <-- hiányzott

    public Booking(int bookingId, Date bookingDate, String status, FitnessClass fitnessClass) {
        this.bookingId = bookingId;
        this.bookingDate = bookingDate;
        this.status = status;
        this.fitnessClass = fitnessClass;
    }

    public int getBookingId() { return this.bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public Date getBookingDate() { return this.bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }

    public String getStatus() { return this.status; }
    public void setStatus(String status) { this.status = status; }

    public FitnessClass getFitnessClass() { return this.fitnessClass; }
    public void setFitnessClass(FitnessClass fitnessClass) {
        this.fitnessClass = fitnessClass;
    }

    public void confirmBooking() {
        this.status = "Confirmed";
        System.out.println("Booking confirmed. Booking ID: " + this.getBookingId());
    }

    public void cancelBooking() {
        this.status = "Cancelled";
        System.out.println("Booking cancelled. Booking ID: " + this.getBookingId());
    }

    public void displayBookingDetails() {
        System.out.println("Booking ID: " + this.getBookingId());
        System.out.println("Date: " + this.getBookingDate());
        System.out.println("Status: " + this.getStatus());
        System.out.println("Class: " + this.getFitnessClass().getClassName());
    }
}