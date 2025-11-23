import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HospitalDAO {
    
    public HospitalDAO() {
        initializeTables();
    }
    
    private void initializeTables() {
        try (Connection conn = DatabaseConnectionH2.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS patients (id INT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(100), age INT, gender VARCHAR(10), phone VARCHAR(15))");
            stmt.execute("CREATE TABLE IF NOT EXISTS doctors (id INT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(100), specialization VARCHAR(100), phone VARCHAR(15))");
            stmt.execute("CREATE TABLE IF NOT EXISTS appointments (id INT PRIMARY KEY AUTO_INCREMENT, patient_id INT, doctor_id INT, appointment_date DATE)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void addPatient(Patient patient) throws SQLException {
        String sql = "INSERT INTO patients (name, age, gender, phone) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnectionH2.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, patient.getName());
            stmt.setInt(2, patient.getAge());
            stmt.setString(3, patient.getGender());
            stmt.setString(4, patient.getPhone());
            stmt.executeUpdate();
        }
    }
    
    public void addDoctor(Doctor doctor) throws SQLException {
        String sql = "INSERT INTO doctors (name, specialization, phone) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnectionH2.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, doctor.getName());
            stmt.setString(2, doctor.getSpecialization());
            stmt.setString(3, doctor.getPhone());
            stmt.executeUpdate();
        }
    }
    
    public List<Patient> getAllPatients() throws SQLException {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients";
        try (Connection conn = DatabaseConnectionH2.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                patients.add(new Patient(rs.getInt("id"), rs.getString("name"), 
                    rs.getInt("age"), rs.getString("gender"), rs.getString("phone")));
            }
        }
        return patients;
    }
    
    public List<Doctor> getAllDoctors() throws SQLException {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors";
        try (Connection conn = DatabaseConnectionH2.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                doctors.add(new Doctor(rs.getInt("id"), rs.getString("name"), 
                    rs.getString("specialization"), rs.getString("phone")));
            }
        }
        return doctors;
    }
    
    public void bookAppointment(int patientId, int doctorId, String date) throws SQLException {
        String sql = "INSERT INTO appointments (patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnectionH2.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, patientId);
            stmt.setInt(2, doctorId);
            stmt.setDate(3, Date.valueOf(date));
            stmt.executeUpdate();
        }
    }
}