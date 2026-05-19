import java.util.Date;

public class Member extends User {
    private int memberId;
    private Date dateOfBirth;
    private String address;
    private String emergencyContact;
    private double joiningFee;

    public Member(int id, String name, String email, String phone,
                  int memberId, Date dateOfBirth, String address,
                  String emergencyContact, double joiningFee) {

        super(id, name, email, phone);
        this.memberId = memberId;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.emergencyContact = emergencyContact;
        this.setJoiningFee(joiningFee);
    }

    @Override
    public void login() {
        System.out.println("Member login successful for: " + this.getName());
    }

    public int getMemberId() { return this.memberId; }
    public void setMemberId(int memberId) { this.memberId = memberId; }

    public Date getDateOfBirth() { return this.dateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getAddress() { return this.address; }
    public void setAddress(String address) {
        if (address != null && !address.trim().isEmpty()) {
            this.address = address;
        }
    }

    public String getEmergencyContact() { return this.emergencyContact; }
    public void setEmergencyContact(String emergencyContact) {
        if (emergencyContact != null && !emergencyContact.trim().isEmpty()) {
            this.emergencyContact = emergencyContact;
        }
    }

    public double getJoiningFee() { return this.joiningFee; }
    public void setJoiningFee(double joiningFee) {
        if (joiningFee >= 0) {
            this.joiningFee = joiningFee;
        } else {
            System.out.println("Joining fee cannot be negative.");
        }
    }

    public void register() {
        System.out.println("Member registration completed for: " + this.getName());
    }

    public void viewClasses() {
        System.out.println(this.getName() + " is viewing MyFitness bootcamp classes.");
    }

    public void bookClass() {
        System.out.println(this.getName() + " selected a bootcamp class.");
    }

    public void manageMembership() {
        System.out.println(this.getName() + " is managing membership options.");
    }

    public void makePayment() {
        System.out.println(this.getName() + " is preparing an online payment.");
    }

    public void displayMemberDetails() {
        System.out.println("Member ID: " + this.getMemberId());
        System.out.println("Name: " + this.getName());
        System.out.println("Email: " + this.getEmail());
    }
}