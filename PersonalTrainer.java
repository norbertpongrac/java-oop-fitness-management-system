public class PersonalTrainer extends Staff {

    private int trainerId;
    private String specialism;
    private String availability;

    public PersonalTrainer(int id, String name, String email, String phone,
                           int staffId, String employmentType,
                           int trainerId, String specialism,
                           String availability) {

        super(id, name, email, phone, staffId, employmentType);

        this.trainerId = trainerId;
        this.setSpecialism(specialism);
        this.setAvailability(availability);
    }

    public int getTrainerId() {
        return this.trainerId;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
    }

    public String getSpecialism() {
        return this.specialism;
    }

    public void setSpecialism(String specialism) {
        if (specialism != null && !specialism.trim().isEmpty()) {
            this.specialism = specialism;
        } else {
            System.out.println("Invalid specialism.");
        }
    }

    public String getAvailability() {
        return this.availability;
    }

    public void setAvailability(String availability) {
        if (availability != null && !availability.trim().isEmpty()) {
            this.availability = availability;
        } else {
            System.out.println("Invalid availability.");
        }
    }

    public void organiseBootcamp() {
        System.out.println(this.getName()
                + " is organising a "
                + this.specialism
                + " bootcamp.");
    }

    public void assignProgramme() {
        System.out.println(this.getName()
                + " assigned a training programme.");
    }
}