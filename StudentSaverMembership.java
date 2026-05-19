import java.util.Date;

public class StudentSaverMembership extends Membership {

    private double discountRate;

    public StudentSaverMembership(int membershipId, Date startDate, Date endDate,
                                  double price, String status,
                                  int durationMonths,
                                  double joiningFee,
                                  double discountRate) {

        super(membershipId, startDate, endDate,
              price, status,
              durationMonths,
              joiningFee);

        this.setDiscountRate(discountRate);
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

    @Override
    public double calculateFee() {

        double total =
                (this.getPrice() * this.getDurationMonths())
                + this.getJoiningFee();

        return total - (total * this.discountRate);
    }
}