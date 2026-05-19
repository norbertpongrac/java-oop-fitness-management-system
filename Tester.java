import java.util.ArrayList;
import java.util.Date;

public class Tester {
    public static void main(String[] args) {

        ArrayList<Member> members = new ArrayList<Member>();
        ArrayList<Staff> staffList = new ArrayList<Staff>();
        ArrayList<Membership> memberships = new ArrayList<Membership>();
        ArrayList<Bootcamp> bootcamps = new ArrayList<Bootcamp>();

        Member member1 = new Member(
                1, "Noemi Miklos", "noemi.miklos@gmail.com", "07123456789",
                1001, new Date(), "Transilvania, Gheorgheni", "Tibor Miklos", 5.00
        );

        Member member2 = new Member(
                2, "Anna Kovacs", "anna.kovacs@gmail.com", "07987654321",
                1002, new Date(), "London", "Peter Kovacs", 5.00
        );

        members.add(member1);
        members.add(member2);

        Staff staff1 = new Staff(
                3, "David Brown", "david.brown@myfitness.com", "07111111111",
                2001, "Full-time"
        );

        Staff staff2 = new Staff(
                6, "Laura Green", "laura.green@myfitness.com", "07444444444",
                2004, "Part-time"
        );

        PersonalTrainer trainer1 = new PersonalTrainer(
                4, "John Smith", "john.smith@myfitness.com", "07222222222",
                2002, "Full-time", 3001, "Strength Training",
                "Monday and Wednesday evenings"
        );

        PersonalTrainer trainer2 = new PersonalTrainer(
                5, "Emily White", "emily.white@myfitness.com", "07333333333",
                2003, "Part-time", 3002, "Endurance Training",
                "Friday evenings and Saturday mornings"
        );

        staffList.add(staff1);
        staffList.add(staff2);
        staffList.add(trainer1);
        staffList.add(trainer2);

        Membership standardMembership = new StandardMembership(
                501, new Date(),
                new Date(System.currentTimeMillis() + 30L * 24 * 60 * 60 * 1000),
                20.99, "Active", 1, 5.00, true
        );

        Membership studentMembership = new StudentSaverMembership(
                502, new Date(),
                new Date(System.currentTimeMillis() + 270L * 24 * 60 * 60 * 1000),
                15.91, "Active", 9, 5.00, 0.20
        );

        Membership payAsYouGoMembership = new PayAsYouGoMembership(
                503, new Date(),
                new Date(System.currentTimeMillis() + 30L * 24 * 60 * 60 * 1000),
                4.95, "Active", 1, 0.00, 4.95, 30
        );

        Membership discountedMembership = new DiscountedMembership(
                504, new Date(),
                new Date(System.currentTimeMillis() + 180L * 24 * 60 * 60 * 1000),
                20.99, "Active", 6, 5.00, 0.30, "Senior citizen"
        );

        memberships.add(standardMembership);
        memberships.add(studentMembership);
        memberships.add(payAsYouGoMembership);
        memberships.add(discountedMembership);

        Bootcamp bootcamp1 = new Bootcamp(
                201, "Fat Burn Bootcamp", "Monday 18:00",
                20, "Fat Burn", 30, 35.50
        );

        Bootcamp bootcamp2 = new Bootcamp(
                202, "Fitness and Endurance", "Wednesday 19:00",
                15, "Fitness & Endurance", 30, 35.50
        );

        Bootcamp bootcamp3 = new Bootcamp(
                203, "Full Body Bootcamp", "Friday 18:30",
                18, "Full Body", 30, 35.50
        );

        bootcamps.add(bootcamp1);
        bootcamps.add(bootcamp2);
        bootcamps.add(bootcamp3);

        System.out.println("=== Member Actions ===");
        member1.login();
        member1.displayMemberDetails();
        member1.register();
        member1.viewClasses();
        member1.manageMembership();
        member1.makePayment();

        System.out.println();

        System.out.println("=== Membership Polymorphism Test ===");

        for (Membership membership : memberships) {
            membership.displayMembershipDetails();
            System.out.printf("Remaining days: %d%n", membership.getRemainingTime());
            System.out.println();
        }

        System.out.println("=== ArrayList Records ===");
        System.out.println("Total members: " + members.size());
        System.out.println("Total staff: " + staffList.size());
        System.out.println("Total memberships: " + memberships.size());
        System.out.println("Total bootcamps: " + bootcamps.size());

        System.out.println();

        System.out.println("=== Staff Availability ===");

        for (Staff staff : staffList) {
            staff.displayStaffDetails();

            if (staff instanceof PersonalTrainer) {
                PersonalTrainer trainer = (PersonalTrainer) staff;
                System.out.println("Trainer ID: " + trainer.getTrainerId());
                System.out.println("Specialism: " + trainer.getSpecialism());
                System.out.println("Availability: " + trainer.getAvailability());
            }

            System.out.println();
        }

        System.out.println("=== Bootcamp Management ===");

        bootcamp1.assignInstructor(trainer1);
        bootcamp1.addParticipant(member1);
        bootcamp1.addParticipant(member2);
        bootcamp1.displayBootcampDetails();

        System.out.println();

        System.out.println("=== Bootcamp Fee Calculation ===");

        System.out.printf("Fee for 1 class: GBP %.2f%n",
                bootcamp1.calculateBootcampFee(1));

        System.out.printf("Fee for 2 classes (7%% discount): GBP %.2f%n",
                bootcamp1.calculateBootcampFee(2));

        System.out.println();

        Booking booking1 = new Booking(
                301,
                new Date(),
                "Pending",
                bootcamp1
        );

        Payment payment1 = new Payment(
                401,
                20.99,
                new Date(),
                "Card",
                "Pending"
        );

        System.out.println("=== Booking and Payment ===");
        booking1.displayBookingDetails();
        booking1.confirmBooking();

        System.out.println();

        payment1.processPayment();
        System.out.println(payment1.generateReceipt());

        System.out.println();

        System.out.println("=== Robustness Tests ===");
        payment1.setAmount(-10);
        bootcamp1.setCapacity(-5);
    }
}