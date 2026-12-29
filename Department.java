public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = (name != null && !name.trim().isEmpty()) ? name.trim() : "General";
        this.doctors = (doctors != null) ? doctors : new Doctor[0];
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors;
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor d : doctors) {
            if (d != null) {
                System.out.println("  - " + d);
            }
        }
    }
}