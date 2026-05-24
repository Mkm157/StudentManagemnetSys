package service;

import dao.StudentDAO;
import dto.StudentDTO;

import java.util.List;

public class StudentService {

    StudentDAO dao = new StudentDAO();

    public boolean addStudent(StudentDTO s) {
        return dao.addStudent(s);
    }

    public List<StudentDTO> viewStudents() {
        return dao.getAllStudents();
    }

    public boolean deleteStudent(int id) {
        return dao.deleteStudent(id);
    }
}
