import java.util.Scanner;
// Abstraction
abstract class Hospital {
    abstract void displayDetails();
}
// Parent class
class Patient extends Hospital {
    // Encapsulation
    private int patientId;
    private String name;
    private int age;
    private String disease;
    static int count = 0;
    // Constructor
    Patient(int id, String name, int age, String disease) {
        this.patientId = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        count++;
    }
    // Getter methods
    public int getPatientId() {
        return patientId;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getDisease() {
        return disease;
    }
    // Setter methods
    public void setDisease(String disease) {
        this.disease = disease;
    }
    // Method overriding
    @Override
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
    }
    // Static method
    static void displayCount() {
        System.out.println("Total Patients: " + count);
    }
}
// Child class
class InPatient extends Patient {
    private int roomNumber;
    private double roomCharge;
    InPatient(int id, String name, int age, String disease,
              int roomNumber, double roomCharge) {
        super(id, name, age, disease);
        this.roomNumber = roomNumber;
        this.roomCharge = roomCharge;
    }
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Charge: " + roomCharge);
    }
}
// Main class
public class hospitalmanagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Patient[] patients = new Patient[100];
        int choice;
        int count = 0;
        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Add In-Patient");
            System.out.println("3. Display All Patients");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Total Patients");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();
                    patients[count] = new Patient(
                        id, name, age, disease
                    );
                    count++;
                    System.out.println("Patient Added Successfully!");
                    break;
                case 2:
                    System.out.print("Enter Patient ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int page = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Disease: ");
                    String pdisease = sc.nextLine();
                    System.out.print("Enter Room Number: ");
                    int room = sc.nextInt();
                    System.out.print("Enter Room Charge: ");
                    double charge = sc.nextDouble();
                    patients[count] = new InPatient(
                        pid, pname, page, pdisease, room, charge
                    );
                    count++;
                    System.out.println("In-Patient Added Successfully!");
                    break;
                case 3:
                    if (count == 0) {
                        System.out.println("No Patients Available");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println("\nPatient " + (i + 1));
                            patients[i].displayDetails();
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter Patient ID to Search: ");
                    int searchId = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (patients[i].getPatientId() == searchId) {
                            patients[i].displayDetails();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Patient Not Found");
                    }
                    break;
                case 5:
                    Patient.displayCount();
                    break;
                case 6:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 6);
        sc.close();
    }
}