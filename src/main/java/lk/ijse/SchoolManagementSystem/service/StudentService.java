package lk.ijse.SchoolManagementSystem.service;

import lk.ijse.SchoolManagementSystem.dto.StudentDTO;

public interface StudentService {
    void saveStudent(StudentDTO  studentDTO);
    void updateStudent(StudentDTO  studentDTO);
    void removeStudent(long studentId);
}
