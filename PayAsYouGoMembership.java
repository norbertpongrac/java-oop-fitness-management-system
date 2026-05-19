import java.util.Date;

public class PayAsYouGoMembership extends Membership {

    private double visitFee; // cost per visit
    private int validityDays;

    public PayAsYouGoMembership(int membershipId, Date startDate, Date endDate,
                                double price, String status,
                                int durationMonths,
                                double joiningFee,
                                double visitFee,
                                int validityDays) {

        super(membershipId, startDate, endDate,
              price, status,
              durationMonths,
              joiningFee);

        this.setVisitFee(visitFee);
        this.setValidityDays(validityDays);
    }

    public double getVisitFee() {
        return this.visitFee;
    }

    public void setVisitFee(double visitFee) {
        if (visitFee >= 0) {
            this.visitFee = visitFee;
        } else {
            System.out.println("Invalid visit fee. Visit fee cannot be negative.");
        }
    }

    public int getValidityDays() {
        return this.validityDays;
    }

    public void setValidityDays(int validityDays) {
        if (validityDays > 0) {
            this.validityDays = validityDays;
        } else {
            System.out.println("Invalid validity period. Validity days must be greater than zero.");
        }
    }

    @Override
    public double calculateFee() {
        return this.getJoiningFee() + this.visitFee;
    }
}