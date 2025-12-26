/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopproject;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;
/**
 *
 * @author Ard Al Jood
 */
public class OOPProjectGUI extends JFrame{

     private RoomsMap roomsMap = new RoomsMap();
    public OOPProjectGUI() {
        setTitle("XNY Hotel");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Welcome to XNY Hotel", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        JButton btnAdmin = new JButton("Admin");
        JButton btnCustomer = new JButton("Customer");
        JButton btnEmployee = new JButton("Employee");

        buttonPanel.add(btnAdmin);
        buttonPanel.add(btnCustomer);
        buttonPanel.add(btnEmployee);
        add(buttonPanel,BorderLayout.CENTER);

        // ADMIN 
        btnAdmin.addActionListener(e -> {
            String pw = JOptionPane.showInputDialog(this, "Enter Admin Password:");
            if (pw != null && pw.equals("0000")) {
                JOptionPane.showMessageDialog(this, "Admin Access Granted!");
                showAdminPanel();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid password!");
            }
        });

        //CUSTOMER
        btnCustomer.addActionListener(e -> {
            JPanel panel = new JPanel(new GridLayout(0, 1));
            JTextField name = new JTextField();
            JTextField phone = new JTextField();
            JTextField email = new JTextField();
            panel.add(new JLabel("Name:")); panel.add(name);
            panel.add(new JLabel("Phone:")); panel.add(phone);
            panel.add(new JLabel("Email:")); panel.add(email);

            int res = JOptionPane.showConfirmDialog(this, panel, "Customer Registration", JOptionPane.OK_CANCEL_OPTION);
            if (res != JOptionPane.OK_OPTION) return;

            User user = new User();
            user.setName(name.getText());
            user.setPhone(phone.getText());
            user.setEmail(email.getText());
            user.saveToDatabase();
            int customerId = DatabaseConnection.getLastInsertedId("Customer");

            //ROOMTYPE
            String[] types = {"SINGLE", "DOUBLE", "SUITE", "DELUXE"};
            String type = (String) JOptionPane.showInputDialog(this, "Choose room type:", "Room Type", JOptionPane.PLAIN_MESSAGE, null, types, types[0]);
            if (type == null) return;

            int nights;
            try {
                nights = Integer.parseInt(JOptionPane.showInputDialog(this, "Number of nights:"));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid number!");
                return;
            }

            int pricePerNight = switch (type) {
                case "SINGLE" -> 500;
                case "DOUBLE" -> 800;
                case "SUITE" -> 1000;
                case "DELUXE" -> 1500;
                default -> 0;
            };

            room ro = new room();
            ro.setRoomtype(type);
            ro.setNight(nights);
            ro.setPayment(pricePerNight * nights);
            ro.saveToDatabase();
            String bookingResult = roomsMap.bookRoom(type);
            JOptionPane.showMessageDialog(this,
                    "Booking Status: " + bookingResult +
                    "\nCustomer: " + name.getText() +
                    "\nRoom Type: " + type +
                    "\nNights: " + nights +
                    "\nTotal: " + ro.getPayment() + "$"
            );
        });

        //EMPLOYEE
        btnEmployee.addActionListener(e -> {
            JPanel panel = new JPanel(new GridLayout(0, 1));
            JTextField name = new JTextField();
            JTextField phone = new JTextField();
            JComboBox<String> jobBox = new JComboBox<>(new String[]{"supervisor", "receptionist", "housekeeper"});
            JTextField hours = new JTextField();

            panel.add(new JLabel("Name:")); panel.add(name);
            panel.add(new JLabel("Phone:")); panel.add(phone);
            panel.add(new JLabel("Job:")); panel.add(jobBox);
            panel.add(new JLabel("Hours Worked:")); panel.add(hours);

            int res = JOptionPane.showConfirmDialog(this, panel, "Employee Registration", JOptionPane.OK_CANCEL_OPTION);
            if (res != JOptionPane.OK_OPTION) return;

            Employee emp = new Employee();
            emp.setName(name.getText());
            emp.setPhone(phone.getText());
            emp.setJob((String) jobBox.getSelectedItem());
            try { emp.setHour(Integer.parseInt(hours.getText())); } catch (NumberFormatException ex) { emp.setHour(0); }

            emp.setSalary(emp.calculateSalary());
            emp.saveToDatabase();
            JOptionPane.showMessageDialog(this, "Employee saved. Salary: " + emp.getSalary() + "$");
        });
    }

    private void showAdminPanel() {
        JFrame frame = new JFrame("Admin Panel");
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(this);

        JButton showEmployees = new JButton("Show Employees");
        JButton showCustomers = new JButton("Show Customers");

        JPanel top = new JPanel();
        top.add(showEmployees);
        top.add(showCustomers);
        frame.add(top, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane();
        frame.add(scroll, BorderLayout.CENTER);

        showEmployees.addActionListener(e ->
                scroll.setViewportView(buildTableFromQuery("SELECT * FROM Employee"))
        );
        showCustomers.addActionListener(e ->
                scroll.setViewportView(buildTableFromQuery("SELECT * FROM Customer"))
        );

        frame.setVisible(true);
    }

    private JTable buildTableFromQuery(String sql) {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            var md = rs.getMetaData();
            int cols = md.getColumnCount();

            Vector<String> colNames = new Vector<>();
            for (int i = 1; i <= cols; i++) colNames.add(md.getColumnName(i));

            Vector<Vector<Object>> data = new Vector<>();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= cols; i++) row.add(rs.getObject(i));
                data.add(row);
            }

            return new JTable(new DefaultTableModel(data, colNames));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading table: " + ex.getMessage());
            return new JTable();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OOPProjectGUI().setVisible(true));
    }
}


