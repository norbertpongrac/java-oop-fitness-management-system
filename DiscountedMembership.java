import java.util.Date;

public class DiscountedMembership extends Membership {

    private double discountRate;
    private String eligibility;

    public DiscountedMembership(int membershipId, Date startDate, Date endDate,
                                double price, String status,
                                int durationMonths,
                                double joiningFee,
                                double discountRate,
                                String eligibility) {

        super(membershipId, startDate, endDate,
              price, status,
              durationMonths,
              joiningFee);

        this.setDiscountRate(discountRate);
        this.setEligibility(eligibility);
    }

    public double getDiscountRate() {
        return this.discountRate;
    }

    public void setDiscountRate(double discountRate) {

        if (discountRate >= 0 && discountRate <= 1) {
            this.discountRate = discountRate;
        } else {
            System.out.println("Invalid discount rate. Must be between 0 and 1.");
        }
    }

    public String getEligibility() {
        return this.eligibility;
    }

    public void setEligibility(String eligibility) {

        if (eligibility != null && !eligibility.isEmpty()) {
            this.eligibility = eligibility;
        } else {
            System.out.println("Invalid eligibility type.");
        }
    }

    @Override
    public double calculateFee() {

        double total =
                (this.getPrice() * this.getDurationMonths())
                + this.getJoiningFee();

        return total - (total * this.discountRate);
    }
}