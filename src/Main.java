import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Patient[] patients = new Patient[3];

        patients[0] = new Patient();
        patients[0].setName("Alex");
        patients[0].setAge(20);
        patients[0].setDiagnosis("Flu");
        patients[0].addCharge(3000);
        patients[1] = new Patient("Karina", 31, "Asthma", 16150);
        patients[2] = new Patient("Adil", 12, "Allergy", 0);

        Doctor[] doctors = new Doctor[3];
        doctors[0] = new Doctor();
        doctors[0].setName("Zhangir");
        doctors[0].setAge(52);
        doctors[0].setSpecialization("Therapist");
        doctors[0].setSalary(400000);
        doctors[1] = new Doctor("Aizhan", 24, "Pulmonologist", 500000);
        doctors[2] = new Doctor("Kylie", 37, "Allergist", 345000);

        Department[] departments = new Department[2];
        departments[0] = new Department("Therapy", new Doctor[]{doctors[0], doctors[1]});
        departments[1] = new Department("Allergy", new Doctor[]{doctors[2]});

        Appointment[] appointments = new Appointment[3];
        appointments[0] = new Appointment(patients[0], doctors[0], "05.01.2027", "10:00", "12");
        appointments[1] = new Appointment(patients[1], doctors[1], "05.01.2027", "11:00", "15");
        appointments[2] = new Appointment(patients[2], doctors[2], "06.01.2027", "09:30", "8");

        for (Department department : departments) {
            department.displayInfo();
        }
        for (Appointment appointment : appointments) {
            appointment.displayInfo();
        }

        Person[] people = {
                patients[0], patients[1], patients[2],
                doctors[0], doctors[1], doctors[2]
        };

        System.out.println("\nPolymorphism demo (Person[])");
        for (Person p : people) {
            p.displayInfo();
        }

        System.out.println("After change");
        doctors[0].setSpecialization("Cardiologist");
        appointments[0].displayInfo();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n Hospital Management Menu ");
            System.out.println("1. Display all patients");
            System.out.println("2. Display all doctors");
            System.out.println("3. Display departments and their doctors");
            System.out.println("4. Display appointments and their details");
            System.out.println("5. Find a person by ID");
            System.out.println("6. Add a patient charge");
            System.out.println("7. Pay a patient bill");
            System.out.println("8. Update a doctor's specialization");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    for (Patient patient : patients) {
                        patient.displayInfo();
                    }
                    break;

                case 2:
                    for (Doctor doctor : doctors) {
                        doctor.displayInfo();
                    }
                    break;

                case 3:
                    for (Department department : departments) {
                        department.displayInfo();
                    }
                    break;

                case 4:
                    for (Appointment appointment : appointments) {
                        appointment.displayInfo();
                    }
                    break;

                case 5: {
                    int id = readInt(scanner, "Enter person ID: ");
                    if (id == Integer.MIN_VALUE) break;

                    Person found = findPersonById(id, patients, doctors);
                    if (found != null) {
                        found.displayInfo();
                    } else {
                        System.out.println("Person with ID " + id + " not found.");
                    }
                    break;
                }

                case 6: {
                    int id = readInt(scanner, "Enter patient ID: ");
                    if (id == Integer.MIN_VALUE) break;

                    Patient patient = findPatientById(id, patients);
                    if (patient == null) {
                        System.out.println("Patient with ID " + id + " not found.");
                        break;
                    }

                    double amount = readDouble(scanner, "Enter charge amount: ");
                    if (Double.isNaN(amount)) break;

                    if (patient.addCharge(amount)) {
                        System.out.println("Charge added. New balance: " + patient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Invalid charge amount. Balance remains unchanged.");
                    }
                    break;
                }

                case 7: {
                    int id = readInt(scanner, "Enter patient ID: ");
                    if (id == Integer.MIN_VALUE) break;

                    Patient patient = findPatientById(id, patients);
                    if (patient == null) {
                        System.out.println("Patient with ID " + id + " not found.");
                        break;
                    }

                    double amount = readDouble(scanner, "Enter payment amount: ");
                    if (Double.isNaN(amount)) break;

                    if (patient.payBill(amount)) {
                        System.out.println("Payment successful. Remaining balance: " + patient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Invalid payment amount or exceeds balance. Balance remains unchanged.");
                    }
                    break;
                }

                case 8: {
                    int id = readInt(scanner, "Enter doctor ID: ");
                    if (id == Integer.MIN_VALUE) break;

                    Doctor doctor = findDoctorById(id, doctors);
                    if (doctor == null) {
                        System.out.println("Doctor with ID " + id + " not found.");
                        break;
                    }

                    System.out.print("Enter new specialization: ");
                    String specialization = scanner.nextLine();
                    String oldSpec = doctor.getSpecialization();
                    doctor.setSpecialization(specialization);

                    if (!doctor.getSpecialization().equals(oldSpec)) {
                        System.out.println("Specialization updated to: " + doctor.getSpecialization());
                    } else {
                        System.out.println("Specialization was not changed (invalid input or same value).");
                    }
                    break;
                }

                case 0:
                    running = false;
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Error: Invalid menu option. Please choose from 0 to 8.");
                    break;
            }

        }

}


    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextInt()) {
            System.out.println("Error: Please enter a valid integer.");
            scanner.next();
            return Integer.MIN_VALUE;
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextDouble()) {
            System.out.println("Error: Please enter a valid number.");
            scanner.next();
            return Double.NaN;
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    private static Person findPersonById(int id, Patient[] patients, Doctor[] doctors) {
        Patient p = findPatientById(id, patients);
        if (p != null) return p;
        return findDoctorById(id, doctors);
    }

    private static Patient findPatientById(int id, Patient[] patients) {
        for (Patient p : patients) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(int id, Doctor[] doctors) {
        for (Doctor d : doctors) {
            if (d != null && d.getId() == id) {
                return d;
            }
        }
        return null;
    }




}


