import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ParticipantsSwing {

    static final String DB_URL = "jdbc:mysql://localhost:3306/kamali";
    static final String USER = "root";
    static final String PASS = "1234567890";

    static DefaultTableModel model;
    static JTable table;

    static JTextField regField;
    static JTextField eventField;
    static JTextField phoneField;
    static JTextField deptField;
    static JTextField priceField;
    static JTextField nameField;

    public static void main(String[] args) {
        JFrame frame = new JFrame("IT Participants");
        frame.setSize(900, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        model = new DefaultTableModel();
        model.addColumn("Reg Num");
        model.addColumn("Event");
        model.addColumn("Phone");
        model.addColumn("Dept");
        model.addColumn("Price");
        model.addColumn("Name");

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 5, 5));

        regField = new JTextField();
        eventField = new JTextField();
        phoneField = new JTextField();
        deptField = new JTextField();
        priceField = new JTextField();
        nameField = new JTextField();

        inputPanel.add(new JLabel("Reg Num"));
        inputPanel.add(regField);

        inputPanel.add(new JLabel("Event"));
        inputPanel.add(eventField);

        inputPanel.add(new JLabel("Phone"));
        inputPanel.add(phoneField);

        inputPanel.add(new JLabel("Dept"));
        inputPanel.add(deptField);

        inputPanel.add(new JLabel("Price"));
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Name"));
        inputPanel.add(nameField);

        frame.add(inputPanel, BorderLayout.NORTH);

        JButton insertBtn = new JButton("Insert");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton clearBtn = new JButton("Clear");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(insertBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);

        frame.add(buttonPanel, BorderLayout.SOUTH);

        loadData();

        insertBtn.addActionListener(e -> insertData(frame));
        updateBtn.addActionListener(e -> updateData(frame));
        deleteBtn.addActionListener(e -> deleteData(frame));
        clearBtn.addActionListener(e -> clearFields());

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                regField.setText(model.getValueAt(row, 0).toString());
                eventField.setText(model.getValueAt(row, 1).toString());
                phoneField.setText(model.getValueAt(row, 2).toString());
                deptField.setText(model.getValueAt(row, 3).toString());
                priceField.setText(model.getValueAt(row, 4).toString());
                nameField.setText(model.getValueAt(row, 5).toString());
            }
        });

        frame.setVisible(true);
    }

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    public static void loadData() {
        try {
            Connection conn = getConnection();
            String sql = "SELECT * FROM it_participants";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            model.setRowCount(0);

            while (rs.next()) {
                String regNum = rs.getString("reg_num");
                String eventName = rs.getString("event_name");
                String phone = rs.getString("ph_num");
                String dept = rs.getString("dept");
                int price = rs.getInt("pay_price");
                String name = rs.getString("name");

                model.addRow(new Object[]{regNum, eventName, phone, dept, price, name});
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Load Failed: " + e.getMessage());
        }
    }

    public static void insertData(JFrame frame) {
        try {
            Connection conn = getConnection();

            String sql = "INSERT INTO it_participants (reg_num, event_name, ph_num, dept, pay_price, name) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, regField.getText());
            pst.setString(2, eventField.getText());
            pst.setString(3, phoneField.getText());
            pst.setString(4, deptField.getText());
            pst.setInt(5, Integer.parseInt(priceField.getText()));
            pst.setString(6, nameField.getText());

            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(frame, "Inserted Successfully");
                loadData();
                clearFields();
            }

            pst.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Insert Failed: " + e.getMessage());
        }
    }

    public static void updateData(JFrame frame) {
        try {
            Connection conn = getConnection();

            String sql = "UPDATE it_participants SET event_name=?, ph_num=?, dept=?, pay_price=?, name=? WHERE reg_num=?";
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, eventField.getText());
            pst.setString(2, phoneField.getText());
            pst.setString(3, deptField.getText());
            pst.setInt(4, Integer.parseInt(priceField.getText()));
            pst.setString(5, nameField.getText());
            pst.setString(6, regField.getText());

            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(frame, "Updated Successfully");
                loadData();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(frame, "No record found to update");
            }

            pst.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Update Failed: " + e.getMessage());
        }
    }

    public static void deleteData(JFrame frame) {
        try {
            Connection conn = getConnection();

            String sql = "DELETE FROM it_participants WHERE reg_num=?";
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, regField.getText());

            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(frame, "Deleted Successfully");
                loadData();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(frame, "No record found to delete");
            }

            pst.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Delete Failed: " + e.getMessage());
        }
    }

    public static void clearFields() {
        regField.setText("");
        eventField.setText("");
        phoneField.setText("");
        deptField.setText("");
        priceField.setText("");
        nameField.setText("");
    }
}