import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient[] patients = new Patient[3];
        patients[0] = new Patient();
        patients[0].setName("Amina");
        patients[0].setAge(24);
        patients[0].setDiagnosis("Flu");
        patients[0].addCharge(5000);

        patients[1] = new Patient("Dias", 31, "Gastritis", 12000);
        patients[2] = new Patient("Madina", 19, "Checkup", 0);

        Doctor[] doctors = new Doctor[3];
        doctors[0] = new Doctor();
        doctors[0].setName("Dr. Nurlybek");
        doctors[0].setAge(45);
        doctors[0].setSpecialization("Cardiology");
        doctors[0].setSalary(450000);

        doctors[1] = new Doctor("Dr. Saule", 38, "Therapy", 380000);
        doctors[2] = new Doctor("Dr. Timur", 52, "Surgery", 600000);

        Department[] departments = new Department[2];
        departments[0] = new Department("Cardiology & Therapy", new Doctor[]{doctors[0], doctors[1]});
        departments[1] = new Department("Surgery", new Doctor[]{doctors[2]});

        Appointment[] appointments = new Appointment[3];
        appointments[0] = new Appointment(patients[0], doctors[0], "2026-12-30", "10:00", "R101");
        appointments[1] = new Appointment(patients[1], doctors[1], "2026-12-30", "11:30", "R204");
        appointments[2] = new Appointment(patients[2], doctors[2], "2026-12-31", "09:00", "R305");

        // Step 9: Polymorphism via Person[]
        Person[] people = new Person[]{
                patients[0], patients[1], patients[2],
                doctors[0], doctors[1], doctors[2]
        };
        System.out.println("--- Polymorphic displayInfo() ---");
        for (Person p : people) {
            p.displayInfo();
        }

        // Demo specialization update reflected in appointment (Step 7)
        System.out.println("\n--- Before doctor specialization update ---");
        appointments[0].displayInfo();
        doctors[0].setSpecialization("Interventional Cardiology");
        System.out.println("--- After doctor specialization update ---");
        appointments[0].displayInfo();

        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        do {
            printMenu();
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
                continue;
            }
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    for (Patient p : patients) p.displayInfo();
                }
                case 2 -> {
                    for (Doctor d : doctors) d.displayInfo();
                }
                case 3 -> {
                    for (Department dep : departments) dep.displayInfo();
                }
                case 4 -> {
                    for (Appointment app : appointments) app.displayInfo();
                }
                case 5 -> {
                    int id = readInt(scanner, "Enter person ID: ");
                    Person found = findPersonById(people, id);
                    if (found == null) {
                        System.out.println("Person not found.");
                    } else {
                        found.displayInfo();
                        System.out.println("Valid name helper: " + found.hasValidName());
                    }
                }
                case 6 -> {
                    int id = readInt(scanner, "Enter patient ID: ");
                    Patient pat = findPatientById(patients, id);
                    if (pat == null) {
                        System.out.println("Patient not found.");
                    } else {
                        double amount = readDouble(scanner, "Enter charge amount: ");
                        if (pat.addCharge(amount)) {
                            System.out.println("Charge added. New balance: " + pat.getOutstandingBalance());
                        } else {
                            System.out.println("Rejected; balance unchanged: " + pat.getOutstandingBalance());
                        }
                    }
                }
                case 7 -> {
                    int id = readInt(scanner, "Enter patient ID: ");
                    Patient pat = findPatientById(patients, id);
                    if (pat == null) {
                        System.out.println("Patient not found.");
                    } else {
                        double amount = readDouble(scanner, "Enter payment amount: ");
                        if (pat.payBill(amount)) {
                            System.out.println("Payment accepted. New balance: " + pat.getOutstandingBalance());
                        } else {
                            System.out.println("Rejected; balance unchanged: " + pat.getOutstandingBalance());
                        }
                    }
                }
                case 8 -> {
                    int id = readInt(scanner, "Enter doctor ID: ");
                    Doctor doc = findDoctorById(doctors, id);
                    if (doc == null) {
                        System.out.println("Doctor not found.");
                    } else {
                        scanner.nextLine();
                        System.out.print("Enter new specialization: ");
                        String spec = scanner.nextLine();
                        doc.setSpecialization(spec);
                        System.out.println("Updated doctor: " + doc);
                    }
                }
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid menu option.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
        System.out.print("Choice: ");
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid integer. " + prompt);
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid number. " + prompt);
            scanner.next();
        }
        return scanner.nextDouble();
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person p : people) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) return d;
        }
        return null;
    }
}