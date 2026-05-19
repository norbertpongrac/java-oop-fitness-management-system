import java.util.Date;

public class StandardMembership extends Membership {

    private double monthlyFee;
    private boolean freezeAvailable;

    public StandardMembership(int membershipId, Date startDate, Date endDate,
                              double monthlyFee, String status,
                              int durationMonths,
                              double joiningFee,
                              boolean freezeAvailable) {

        super(membershipId, startDate, endDate,
              monthlyFee, status,
              durationMonths,
              joiningFee);

        this.setMonthlyFee(monthlyFee);
        this.freezeAvailable = freezeAvailable;
    }

    public double getMonthlyFee() {
        return this.monthlyFee;
    }

    public void setMonthlyFee(double monthlyFee) {
        if (monthlyFee >= 0) {
            this.monthlyFee = monthlyFee;
            this.setPrice(monthlyFee);
        } else {
            System.out.println("Invalid monthly fee. Monthly fee cannot be negative.");
        }
    }

    public boolean getFreezeAvailable() {
        return this.freezeAvailable;
    }

    public void setFreezeAvailable(boolean freezeAvailable) {
        this.freezeAvailable = freezeAvailable;
    }

    @Override
    public double calculateFee() {
        return (this.getPrice() * this.getDurationMonths())
                + this.getJoiningFee();
    }

    public void freezeMembership() {
        if (this.freezeAvailable) {
            System.out.println("Standard membership has been frozen.");
        } else {
            System.out.println("Membership freeze is not available.");
        }
    }
}