import java.sql.SQLException;
import java.util.Scanner;

public class HospitalManagementSystem {
    private static HospitalDAO dao = new HospitalDAO();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Hospital Management System ===");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. View Patients");
            System.out.println("4. View Doctors");
            System.out.println("5. Book Appointment");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (choice) {
                    case 1: addPatient(); break;
                    case 2: addDoctor(); break;
                    case 3: viewPatients(); break;
                    case 4: viewDoctors(); break;
                    case 5: bookAppointment(); break;
                    case 6: System.exit(0); break;
                    default: System.out.println("Invalid option!");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }
    
    private static void addPatient() throws SQLException {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        
        dao.addPatient(new Patient(name, age, gender, phone));
        System.out.println("Patient added successfully!");
    }
    
    private static void addDoctor() throws SQLException {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Specialization: ");
        String specialization = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        
        dao.addDoctor(new Doctor(name, specialization, phone));
        System.out.println("Doctor added successfully!");
    }
    
    private static void viewPatients() throws SQLException {
        dao.getAllPatients().forEach(System.out::println);
    }
    
    private static void viewDoctors() throws SQLException {
        dao.getAllDoctors().forEach(System.out::println);
    }
    
    private static void bookAppointment() throws SQLException {
        System.out.print("Patient ID: ");
        int patientId = scanner.nextInt();
        System.out.print("Doctor ID: ");
        int doctorId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();
        
        try {
            dao.bookAppointment(patientId, doctorId, date);
            System.out.println("Appointment booked successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date format. Use YYYY-MM-DD (e.g., 2024-12-25)");
        }
    }
}