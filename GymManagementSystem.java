import java.util.ArrayList;
import java.util.Date;

public class GymManagementSystem {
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
                2, "Ildiko Mate", "ildiko.mate@email.com", "07987654321",
                1002, new Date(), "London", "Rozsika Mate", 5.00
        );

        members.add(member1);
        members.add(member2);

        Staff staff1 = new Staff(
                10, "Sarah Brown", "sarah@myfitness.com", "07000111111",
                501, "Full-time"
        );

        Staff staff2 = new Staff(
                11, "Mark Wilson", "mark@myfitness.com", "07000222222",
                502, "Part-time"
        );

        PersonalTrainer trainer1 = new PersonalTrainer(
                12, "James Taylor", "james@myfitness.com", "07000333333",
                503, "Full-time", 701, "Fat Burn",
                "Monday and Wednesday evenings"
        );

        PersonalTrainer trainer2 = new PersonalTrainer(
                13, "Emily Davis", "emily@myfitness.com", "07000444444",
                504, "Part-time", 702, "Full Body",
                "Friday evenings"
        );

        staffList.add(staff1);
        staffList.add(staff2);
        staffList.add(trainer1);
        staffList.add(trainer2);

        Membership standard = new StandardMembership(
                201, new Date(),
                new Date(System.currentTimeMillis() + 30L * 24 * 60 * 60 * 1000),
                20.99, "Active", 1, 5.00, true
        );

        Membership student = new StudentSaverMembership(
                202, new Date(),
                new Date(System.currentTimeMillis() + 270L * 24 * 60 * 60 * 1000),
                15.91, "Active", 9, 0.00, 0.20
        );

        Membership payAsYouGo = new PayAsYouGoMembership(
                203, new Date(),
                new Date(System.currentTimeMillis() + 30L * 24 * 60 * 60 * 1000),
                4.95, "Active", 1, 0.00, 4.95, 30
        );

        Membership discounted = new DiscountedMembership(
                204, new Date(),
                new Date(System.currentTimeMillis() + 180L * 24 * 60 * 60 * 1000),
                20.99, "Active", 6, 5.00, 0.30, "Senior citizen"
        );

        memberships.add(standard);
        memberships.add(student);
        memberships.add(payAsYouGo);
        memberships.add(discounted);

        Bootcamp fatBurn = new Bootcamp(
                301, "Fat Burn Bootcamp", "Monday 18:00",
                20, "Fat Burn", 30, 35.50
        );

        Bootcamp endurance = new Bootcamp(
                302, "Fitness and Endurance", "Wednesday 19:00",
                15, "Fitness & Endurance", 30, 35.50
        );

        Bootcamp fullBody = new Bootcamp(
                303, "Full Body Bootcamp", "Friday 17:30",
                18, "Full Body", 30, 35.50
        );

        bootcamps.add(fatBurn);
        bootcamps.add(endurance);
        bootcamps.add(fullBody);

        System.out.println("---- Staff Details and Availability ----");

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

        System.out.println("---- Membership Details ----");

        for (Membership membership : memberships) {
            membership.displayMembershipDetails();
            System.out.println("Remaining days: " + membership.getRemainingTime());
            System.out.println();
        }

        System.out.println("---- Updating Gym Records ----");

        memberships.remove(payAsYouGo);
        System.out.println("Pay-as-you-go membership removed from records.");

        memberships.add(payAsYouGo);
        System.out.println("Pay-as-you-go membership added back to records.");

        System.out.println();

        System.out.println("---- Bootcamp Management ----");

        fatBurn.assignInstructor(trainer1);
        endurance.assignInstructor(trainer1);
        fullBody.assignInstructor(trainer2);

        fatBurn.addParticipant(member1);
        endurance.addParticipant(member1);
        fullBody.addParticipant(member2);

        System.out.println();

        for (Bootcamp bootcamp : bootcamps) {
            bootcamp.displayBootcampDetails();
            System.out.println();
        }

        System.out.println("---- Fee Calculation ----");

        double oneClassFee = fatBurn.calculateBootcampFee(1);
        double twoClassFee = fatBurn.calculateBootcampFee(2);

        System.out.printf("Fee for one bootcamp class: GBP %.2f%n", oneClassFee);
        System.out.printf("Fee for two bootcamp classes with 7%% discount: GBP %.2f%n", twoClassFee);

        System.out.println();

        System.out.println("---- Booking and Payment ----");

        Booking booking1 = new Booking(
                401,
                new Date(),
                "Pending",
                fatBurn
        );

        Payment payment1 = new Payment(
                501,
                20.99,
                new Date(),
                "Card",
                "Pending"
        );

        booking1.displayBookingDetails();
        booking1.confirmBooking();

        System.out.println();

        payment1.processPayment();
        System.out.println(payment1.generateReceipt());

        System.out.println();

        System.out.println("---- Test Case Output ----");

        System.out.println("Member name: " + member1.getName());
        System.out.println("Phone number: " + member1.getPhone());
        System.out.println("Instructor name: " + trainer1.getName());
        System.out.println("Instructor availability: " + trainer1.getAvailability());
        System.out.println("Bootcamp class: " + fatBurn.getClassName());
    }
}