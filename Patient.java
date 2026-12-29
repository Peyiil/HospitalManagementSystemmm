public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
        setDiagnosis(diagnosis);
        if (isNonNegativeFinite(outstandingBalance)) {
            this.outstandingBalance = outstandingBalance;
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis) {
        if (diagnosis != null && !diagnosis.trim().isEmpty()) {
            this.diagnosis = diagnosis.trim();
        }
    }

    private boolean isPositiveFinite(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    private boolean isNonNegativeFinite(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isPositiveFinite(amount) || !Double.isFinite(outstandingBalance + amount)) {
            return false;
        }
        outstandingBalance += amount;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isPositiveFinite(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Patient{id=" + id
                + ", name='" + getName() + "'"
                + ", age=" + getAge()
                + ", diagnosis='" + diagnosis + "'"
                + ", balance=" + outstandingBalance + "}";
    }
}
