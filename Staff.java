public class Staff extends User {

    private int staffId;
    private String employmentType;

    public Staff(int id, String name, String email, String phone,
                 int staffId, String employmentType) {

        super(id, name, email, phone);
        this.staffId = staffId;
        this.setEmploymentType(employmentType);
    }

    public int getStaffId() {
        return this.staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public String getEmploymentType() {
        return this.employmentType;
    }

    public void setEmploymentType(String employmentType) {
        if (employmentType != null && !employmentType.trim().isEmpty()) {
            this.employmentType = employmentType;
        } else {
            System.out.println("Invalid employment type.");
        }
    }

    @Override
    public void login() {
        System.out.println("Login successful for staff: " + this.getName());
    }

    public void manageGymSafety() {
        System.out.println(this.getName() + " is checking gym safety.");
    }

    public void supportMembers() {
        System.out.println(this.getName() + " is supporting gym members.");
    }

    public void displayStaffDetails() {
        System.out.println("Staff ID: " + this.staffId);
        System.out.println("Name: " + this.getName());
        System.out.println("Employment Type: " + this.employmentType);
    }
}