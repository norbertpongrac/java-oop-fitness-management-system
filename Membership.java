import java.util.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;

public abstract class Membership {
    private int membershipId;
    private Date startDate;
    private Date endDate;
    private double price;
    private String status;
    private int durationMonths;
    private double joiningFee;

    public Membership(int membershipId, Date startDate, Date endDate,
                      double price, String status, int durationMonths, double joiningFee) {

        this.membershipId = membershipId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.setPrice(price);
        this.status = status;
        this.setDurationMonths(durationMonths);
        this.setJoiningFee(joiningFee);
    }

    public int getMembershipId() { return this.membershipId; }
    public void setMembershipId(int membershipId) { this.membershipId = membershipId; }

    public Date getStartDate() { return this.startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return this.endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public double getPrice() { return this.price; }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Invalid membership price. Price cannot be negative.");
        }
    }

    public String getStatus() { return this.status; }
    public void setStatus(String status) { this.status = status; }

    public int getDurationMonths() { return this.durationMonths; }

    public void setDurationMonths(int durationMonths) {
        if (durationMonths > 0) {
            this.durationMonths = durationMonths;
        } else {
            System.out.println("Invalid duration. Duration must be greater than zero.");
        }
    }

    public double getJoiningFee() { return this.joiningFee; }

    public void setJoiningFee(double joiningFee) {
        if (joiningFee >= 0) {
            this.joiningFee = joiningFee;
        } else {
            System.out.println("Invalid joining fee. Joining fee cannot be negative.");
        }
    }

    public abstract double calculateFee();

    public long getRemainingTime() {
        if (this.endDate == null) {
            return 0;
        }

        LocalDate today = LocalDate.now();

        LocalDate end = this.endDate.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        return ChronoUnit.DAYS.between(today, end);
    }

    public void displayMembershipDetails() {
        System.out.println("Membership ID: " + this.getMembershipId());
        System.out.println("Status: " + this.getStatus());
        System.out.println("Base Price: GBP " + this.getPrice());
        System.out.println("Duration: " + this.getDurationMonths() + " months");
        System.out.println("Joining Fee: GBP " + this.getJoiningFee());
        System.out.printf("Total Fee: GBP %.2f%n", calculateFee());
    }
}