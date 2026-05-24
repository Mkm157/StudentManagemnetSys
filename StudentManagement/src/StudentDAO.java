
package dao;

import dto.StudentDTO;
import util.DBConnection;

import java.sql.*;
import java.util.*;

public class StudentDAO {

    public boolean addStudent(StudentDTO s) {

        try (Connection con = DBConnection.getConnection()) {

            String sql =
                "INSERT INTO students(name, course, marks) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setString(2, s.getCourse());
            ps.setDouble(3, s.getMarks());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<StudentDTO> getAllStudents() {

        List<StudentDTO> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            ResultSet rs =
                con.createStatement().executeQuery("SELECT * FROM students");

            while (rs.next()) {

                StudentDTO s = new StudentDTO();

                s.setStudentId(rs.getInt("student_id"));
                s.setName(rs.getString("name"));
                s.setCourse(rs.getString("course"));
                s.setMarks(rs.getDouble("marks"));

                list.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean deleteStudent(int id) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "DELETE FROM students WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

