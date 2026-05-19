public class FitnessClass {
    private int classId;
    private String className;
    private String schedule;
    private int capacity;

    public FitnessClass(int classId, String className, String schedule, int capacity) {
        this.classId = classId;
        this.className = className;
        this.schedule = schedule;
        this.setCapacity(capacity);
    }

    public int getClassId() { return this.classId; }
    public void setClassId(int classId) { this.classId = classId; }

    public String getClassName() { return this.className; }
    public void setClassName(String className) { this.className = className; }

    public String getSchedule() { return this.schedule; }
    public void setSchedule(String schedule) { this.schedule = schedule; }

    public int getCapacity() { return this.capacity; }

    public void setCapacity(int capacity) {
        if (capacity >= 0) {
            this.capacity = capacity;
        } else {
            System.out.println("Invalid capacity. Capacity cannot be negative.");
        }
    }

    public boolean checkAvailability() {
        return this.capacity > 0;
    }

    public void displayClassDetails() {
        System.out.println("Class Details: " + this.getClassId() + " " + this.getClassName()
                + " " + this.getSchedule() + " Capacity: " + this.getCapacity());
    }
}
