public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0.0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = "Not assigned";
        this.salary = 0.0;
        setSpecialization(specialization);
        setSalary(salary);
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public void setSpecialization(String specialization) {
        if (specialization != null && !specialization.trim().isEmpty()) {
            this.specialization = specialization.trim();
        }
    }

    public void setSalary(double salary) {
        if (isNonNegativeFinite(salary)) {
            this.salary = salary;
        }
    }

    private boolean isNonNegativeFinite(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Doctor{id=" + id
                + ", name='" + getName() + "'"
                + ", age=" + getAge()
                + ", specialization='" + specialization + "'"
                + ", salary=" + salary + "}";
    }
}