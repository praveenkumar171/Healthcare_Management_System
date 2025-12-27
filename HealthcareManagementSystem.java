import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class HealthcareManagementSystem extends JFrame {

    // Database Info
    final String DB_URL = "jdbc:mysql://localhost:3306/healthcaredb";
    final String DB_USER = "root";
    final String DB_PASS = "root";
    
    // Components
    JButton patientBtn, doctorBtn, appointmentBtn, recordBtn, billingBtn;

    public HealthcareManagementSystem() {
        setTitle("Healthcare Management System");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Healthcare Management System", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));
        buttonPanel.setBackground(new Color(245, 250, 255));

        patientBtn = new JButton("Patient Registration");
        doctorBtn = new JButton("Doctor Management");
        appointmentBtn = new JButton("Book Appointment");
        recordBtn = new JButton("Medical Records");
        billingBtn = new JButton("Billing System");

        for (JButton btn : new JButton[]{patientBtn, doctorBtn, appointmentBtn, recordBtn, billingBtn}) {
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            btn.setBackground(new Color(66, 133, 244));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);

        patientBtn.addActionListener(e -> openPatientForm());
        doctorBtn.addActionListener(e -> openDoctorForm());
        appointmentBtn.addActionListener(e -> openAppointmentForm());
        recordBtn.addActionListener(e -> openRecordForm());
        billingBtn.addActionListener(e -> openBillingForm());

        setVisible(true);
    }

    // Module 1: Patient Registration
    private void openPatientForm() {
        JFrame frame = new JFrame("Patient Registration");
        frame.setSize(420, 420);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JLabel header = new JLabel("Patient Registration", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        frame.add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        formPanel.setBackground(new Color(245, 250, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(18);
        JLabel genderLabel = new JLabel("Gender:");
        JComboBox<String> genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        JLabel dobLabel = new JLabel("Date of Birth (YYYY-MM-DD):");
        JTextField dobField = new JTextField(18);
        JLabel phoneLabel = new JLabel("Phone:");
        JTextField phoneField = new JTextField(18);
        JLabel addressLabel = new JLabel("Address:");
        JTextField addressField = new JTextField(18);
        JButton saveBtn = new JButton("Save Patient");
        saveBtn.setBackground(new Color(52, 168, 83));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(nameLabel, gbc);
        gbc.gridx = 1; formPanel.add(nameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(genderLabel, gbc);
        gbc.gridx = 1; formPanel.add(genderBox, gbc);
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(dobLabel, gbc);
        gbc.gridx = 1; formPanel.add(dobField, gbc);
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(phoneLabel, gbc);
        gbc.gridx = 1; formPanel.add(phoneField, gbc);
        gbc.gridx = 0; gbc.gridy = 4; formPanel.add(addressLabel, gbc);
        gbc.gridx = 1; formPanel.add(addressField, gbc);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; formPanel.add(saveBtn, gbc);

        frame.add(formPanel, BorderLayout.CENTER);

        saveBtn.addActionListener(e -> {
            try {
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                String sql = "INSERT INTO patient (name, gender, dob, phone, address) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, nameField.getText());
                stmt.setString(2, (String)genderBox.getSelectedItem());
                stmt.setString(3, dobField.getText());
                stmt.setString(4, phoneField.getText());
                stmt.setString(5, addressField.getText());

                int result = stmt.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(frame, "Patient Registered Successfully!");
                    frame.dispose();
                }
                stmt.close();
                conn.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        frame.setVisible(true);
    }

    private void openDoctorForm() {
        JFrame frame = new JFrame("Doctor Management");
        frame.setSize(420, 350);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JLabel header = new JLabel("Doctor Management", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        frame.add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        formPanel.setBackground(new Color(245, 250, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(18);
        JLabel specializationLabel = new JLabel("Specialization:");
        JTextField specializationField = new JTextField(18);
        JLabel phoneLabel = new JLabel("Phone:");
        JTextField phoneField = new JTextField(18);
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField(18);
        JButton saveBtn = new JButton("Save Doctor");
        saveBtn.setBackground(new Color(52, 168, 83));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(nameLabel, gbc);
        gbc.gridx = 1; formPanel.add(nameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(specializationLabel, gbc);
        gbc.gridx = 1; formPanel.add(specializationField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(phoneLabel, gbc);
        gbc.gridx = 1; formPanel.add(phoneField, gbc);
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(emailLabel, gbc);
        gbc.gridx = 1; formPanel.add(emailField, gbc);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; formPanel.add(saveBtn, gbc);

        frame.add(formPanel, BorderLayout.CENTER);

        saveBtn.addActionListener(e -> {
            try {
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                String sql = "INSERT INTO doctors (name, specialization, phone, email) VALUES (?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, nameField.getText());
                stmt.setString(2, specializationField.getText());
                stmt.setString(3, phoneField.getText());
                stmt.setString(4, emailField.getText());

                int result = stmt.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(frame, "Doctor Registered Successfully!");
                    frame.dispose();
                }
                stmt.close();
                conn.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        frame.setVisible(true);
    }

    // Module 3: Appointment Booking
    private void openAppointmentForm() {
        JFrame frame = new JFrame("Book Appointment");
        frame.setSize(420, 350);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JLabel header = new JLabel("Book Appointment", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        frame.add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        formPanel.setBackground(new Color(245, 250, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel patientLabel = new JLabel("Patient:");
        JComboBox<String> patientBox = new JComboBox<>();
        JLabel doctorLabel = new JLabel("Doctor:");
        JComboBox<String> doctorBox = new JComboBox<>();
        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        JTextField dateField = new JTextField(18);
        JLabel timeLabel = new JLabel("Time (HH:MM):");
        JTextField timeField = new JTextField(18);
        JButton bookBtn = new JButton("Book");
        bookBtn.setBackground(new Color(52, 168, 83));
        bookBtn.setForeground(Color.WHITE);
        bookBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));

        // Fetch patients and doctors from DB
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT patient_id, name FROM patient");
            while (rs.next()) {
                patientBox.addItem(rs.getInt("patient_id") + " - " + rs.getString("name"));
            }
            rs.close();
            rs = stmt.executeQuery("SELECT doctor_id, name FROM doctors");
            while (rs.next()) {
                doctorBox.addItem(rs.getInt("doctor_id") + " - " + rs.getString("name"));
            }
            stmt.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(frame, "Error loading patients/doctors: " + ex.getMessage());
        }

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(patientLabel, gbc);
        gbc.gridx = 1; formPanel.add(patientBox, gbc);
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(doctorLabel, gbc);
        gbc.gridx = 1; formPanel.add(doctorBox, gbc);
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(dateLabel, gbc);
        gbc.gridx = 1; formPanel.add(dateField, gbc);
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(timeLabel, gbc);
        gbc.gridx = 1; formPanel.add(timeField, gbc);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; formPanel.add(bookBtn, gbc);

        frame.add(formPanel, BorderLayout.CENTER);

        bookBtn.addActionListener(e -> {
            try {
                String patientStr = (String) patientBox.getSelectedItem();
                String doctorStr = (String) doctorBox.getSelectedItem();
                int patientId = Integer.parseInt(patientStr.split(" - ")[0]);
                int doctorId = Integer.parseInt(doctorStr.split(" - ")[0]);
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                String sql = "INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, status) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, patientId);
                stmt.setInt(2, doctorId);
                stmt.setString(3, dateField.getText());
                stmt.setString(4, timeField.getText());
                stmt.setString(5, "Scheduled");

                int result = stmt.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(frame, "Appointment Booked Successfully!");
                    frame.dispose();
                }
                stmt.close();
                conn.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        frame.setVisible(true);
    }

    // Module 4: Medical Records
    private void openRecordForm() {
        JFrame frame = new JFrame("Medical Records");
        frame.setSize(420, 420);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JLabel header = new JLabel("Medical Records", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        frame.add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        formPanel.setBackground(new Color(245, 250, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel patientIdLabel = new JLabel("Patient ID:");
        JTextField patientIdField = new JTextField(18);
        JLabel doctorIdLabel = new JLabel("Doctor ID:");
        JTextField doctorIdField = new JTextField(18);
        JLabel diagnosisLabel = new JLabel("Diagnosis:");
        JTextField diagnosisField = new JTextField(40);
        JLabel prescriptionLabel = new JLabel("Prescription:");
        JTextField prescriptionField = new JTextField(40);
        JLabel dateLabel = new JLabel("Record Date (YYYY-MM-DD):");
        JTextField dateField = new JTextField(18);
        JButton saveBtn = new JButton("Save Record");
        saveBtn.setBackground(new Color(52, 168, 83));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(patientIdLabel, gbc);
        gbc.gridx = 1; formPanel.add(patientIdField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(doctorIdLabel, gbc);
        gbc.gridx = 1; formPanel.add(doctorIdField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(diagnosisLabel, gbc);
        gbc.gridx = 1; gbc.weightx = 1.5; formPanel.add(diagnosisField, gbc);
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(prescriptionLabel, gbc);
        gbc.gridx = 1; gbc.weightx = 1.5; formPanel.add(prescriptionField, gbc);
        gbc.gridx = 0; gbc.gridy = 4; formPanel.add(dateLabel, gbc);
        gbc.gridx = 1; formPanel.add(dateField, gbc);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; formPanel.add(saveBtn, gbc);

        frame.add(formPanel, BorderLayout.CENTER);

        saveBtn.addActionListener(e -> {
            try {
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                String sql = "INSERT INTO medical_records (patient_id, doctor_id, diagnosis, prescription, record_date) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, Integer.parseInt(patientIdField.getText()));
                stmt.setInt(2, Integer.parseInt(doctorIdField.getText()));
                stmt.setString(3, diagnosisField.getText());
                stmt.setString(4, prescriptionField.getText());
                stmt.setString(5, dateField.getText());

                int result = stmt.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(frame, "Medical Record Saved Successfully!");
                    frame.dispose();
                }
                stmt.close();
                conn.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        frame.setVisible(true);
    }

    // Module 5: Billing System
    private void openBillingForm() {
        JFrame frame = new JFrame("Billing System");
        frame.setSize(420, 320);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JLabel header = new JLabel("Billing System", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        frame.add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        formPanel.setBackground(new Color(245, 250, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel appointmentIdLabel = new JLabel("Appointment ID:");
        JTextField appointmentIdField = new JTextField(18);
        JLabel amountLabel = new JLabel("Amount:");
        JTextField amountField = new JTextField(18);
        JLabel statusLabel = new JLabel("Payment Status:");
        JComboBox<String> statusBox = new JComboBox<>(new String[]{"Paid", "Pending"});
        JButton saveBtn = new JButton("Save Bill");
        saveBtn.setBackground(new Color(52, 168, 83));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(appointmentIdLabel, gbc);
        gbc.gridx = 1; formPanel.add(appointmentIdField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(amountLabel, gbc);
        gbc.gridx = 1; formPanel.add(amountField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(statusLabel, gbc);
        gbc.gridx = 1; formPanel.add(statusBox, gbc);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; formPanel.add(saveBtn, gbc);

        frame.add(formPanel, BorderLayout.CENTER);

        saveBtn.addActionListener(e -> {
            try {
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                String sql = "INSERT INTO billing (appointment_id, amount, payment_status) VALUES (?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, Integer.parseInt(appointmentIdField.getText()));
                stmt.setBigDecimal(2, new java.math.BigDecimal(amountField.getText()));
                stmt.setString(3, (String)statusBox.getSelectedItem());

                int result = stmt.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(frame, "Bill Saved Successfully!");
                    frame.dispose();
                }
                stmt.close();
                conn.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        // Load JDBC driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "MySQL JDBC Driver not found.");
            return;
        }

        SwingUtilities.invokeLater(() -> new HealthcareManagementSystem());
    }
}
