package main;

import dto.StudentDTO;
import service.StudentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import dao.StudentDAO;

import java.awt.*;

public class StudentApp extends JFrame {

    JTextField nameField;
    JTextField courseField;
    JTextField marksField;
    JTextField deleteField;
    JTable table;
    DefaultTableModel model;

    StudentService service = new StudentService();

    public StudentApp() {

        setTitle("Student Management System");
        setSize(700, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel topPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        topPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        topPanel.add(nameField);

        topPanel.add(new JLabel("Course:"));
        courseField = new JTextField();
        topPanel.add(courseField);
        topPanel.add(new JLabel("Marks:"));
        marksField = new JTextField();
        topPanel.add(marksField);

        JButton addBtn = new JButton("Add Student");
        JButton viewBtn = new JButton("View Students");

        topPanel.add(addBtn);
        topPanel.add(viewBtn);

        add(topPanel, BorderLayout.NORTH);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Course");
        model.addColumn("Marks");

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout());
        bottomPanel.add(new JLabel("Student ID to Delete:"));
        deleteField = new JTextField(10);
        bottomPanel.add(deleteField);

        JButton deleteBtn = new JButton("Delete Student");
        bottomPanel.add(deleteBtn);

        add(bottomPanel, BorderLayout.SOUTH);


        
        addBtn.addActionListener(e -> addStudent());

        viewBtn.addActionListener(e -> {
            try {
                StudentDAO dao = new StudentDAO();

                List students = (List) dao.getAllStudents();

                DefaultTableModel tableModel = null;
				// Clear old rows
                tableModel.setRowCount(0);

                StudentDTO[] student = null;
				// Add rows to table
                for (StudentDTO s : student) {
                    tableModel.addRow(new Object[]{
                        s.getStudentId(),
                        s.getName(),
                        s.getCourse(),
                        s.getMarks()
                    });
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Error loading students");
            }
        });

        deleteBtn.addActionListener(e -> deleteStudent());

        setVisible(true);
    }
    void addStudent() {

        try {

            StudentDTO s = new StudentDTO();

            s.setName(nameField.getText());
            s.setCourse(courseField.getText());
            s.setMarks(Double.parseDouble(marksField.getText()));

            boolean status = service.addStudent(s);

            if (status) {
                JOptionPane.showMessageDialog(this,
                    "Student Added Successfully");

                nameField.setText("");
                courseField.setText("");
                marksField.setText("");

                loadStudents();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Failed To Add Student");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Invalid Input");
        }
    }


    

    void loadStudents() {

        model.setRowCount(0);

        for (StudentDTO s : service.viewStudents()) {

            model.addRow(new Object[]{
                s.getStudentId(),
                s.getName(),
                s.getCourse(),
                s.getMarks()
            });
        }
    }
    void deleteStudent() {

        try {

            int id = Integer.parseInt(deleteField.getText());

            boolean status = service.deleteStudent(id);
            if (status) {
                JOptionPane.showMessageDialog(this,
                    "Student Deleted Successfully");

                deleteField.setText("");

                loadStudents();

            } else {
                JOptionPane.showMessageDialog(this,
                    "Delete Failed");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Invalid Student ID");
        }
    }

    public static void main(String[] args) {
    	 SwingUtilities.invokeLater(() -> new StudentApp());
    }
}

    