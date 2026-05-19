import java.util.ArrayList;

public class Bootcamp extends FitnessClass implements BootcampFeeCalculator {
    private String bootcampType;
    private int durationDays;
    private double monthlyFee;
    private PersonalTrainer instructor;
    private ArrayList<Member> participants;

    public Bootcamp(int classId, String className, String schedule, int capacity,
                    String bootcampType, int durationDays, double monthlyFee) {
        super(classId, className, schedule, capacity);
        this.bootcampType = bootcampType;
        this.setDurationDays(durationDays);
        this.setMonthlyFee(monthlyFee);
        this.participants = new ArrayList<Member>();
    }

    public String getBootcampType() { return this.bootcampType; }
    public void setBootcampType(String bootcampType) { this.bootcampType = bootcampType; }

    public int getDurationDays() { return this.durationDays; }
    public void setDurationDays(int durationDays) {
        if (durationDays > 0) {
            this.durationDays = durationDays;
        } else {
            System.out.println("Duration must be greater than zero.");
        }
    }

    public double getMonthlyFee() { return this.monthlyFee; }
    public void setMonthlyFee(double monthlyFee) {
        if (monthlyFee >= 0) {
            this.monthlyFee = monthlyFee;
        } else {
            System.out.println("Monthly fee cannot be negative.");
        }
    }

    public PersonalTrainer getInstructor() { return this.instructor; }

    public void assignInstructor(PersonalTrainer instructor) {
        this.instructor = instructor;
        System.out.println(instructor.getName() + " assigned to " + this.getClassName());
    }

    public void addParticipant(Member member) {
        if (participants.size() < this.getCapacity()) {
            participants.add(member);
            System.out.println(member.getName() + " added to " + this.getClassName());
        } else {
            System.out.println("Bootcamp is full.");
        }
    }

    public void removeParticipant(Member member) {
        participants.remove(member);
        System.out.println(member.getName() + " removed from " + this.getClassName());
    }

    @Override
    public double calculateBootcampFee(int numberOfClasses) {
        if (numberOfClasses <= 0) {
            System.out.println("Number of classes must be greater than zero.");
            return 0;
        }

        double total = this.monthlyFee * numberOfClasses;

        if (numberOfClasses >= 2) {
            total = total - (total * 0.07);
        }

        return total;
    }

    public void displayBootcampDetails() {
        System.out.println("Bootcamp: " + this.getClassName());
        System.out.println("Type: " + this.bootcampType);
        System.out.println("Duration: " + this.durationDays + " days");
        System.out.println("Monthly Fee: GBP " + this.monthlyFee);
        System.out.println("Participants: " + this.participants.size());

        if (this.instructor != null) {
            System.out.println("Instructor: " + this.instructor.getName());
        }
    }
}