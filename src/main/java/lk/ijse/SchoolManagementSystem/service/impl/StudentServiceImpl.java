package lk.ijse.SchoolManagementSystem.service.impl;

import lk.ijse.SchoolManagementSystem.dto.StudentDTO;
import lk.ijse.SchoolManagementSystem.entity.Section;
import lk.ijse.SchoolManagementSystem.entity.Student;
import lk.ijse.SchoolManagementSystem.enums.StudentStatus;
import lk.ijse.SchoolManagementSystem.repository.SectionRepository;
import lk.ijse.SchoolManagementSystem.repository.StudentRepository;
import lk.ijse.SchoolManagementSystem.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final SectionRepository sectionRepository;

    public StudentServiceImpl(StudentRepository studentRepository, SectionRepository sectionRepository) {
        this.studentRepository = studentRepository;
        this.sectionRepository = sectionRepository;
    }

    @Override
    public void saveStudent(StudentDTO studentDTO) {
        log.info("saveStudent");
        try {

            Student student = new Student();
            student.setStudentName(studentDTO.getStudentName());
            student.setAddress(studentDTO.getAddress());
            student.setStudentStatus(StudentStatus.ACTIVE);

            Optional<Section> optionalSection = sectionRepository.findById((int) studentDTO.getSectionId());
            if (!optionalSection.isPresent()) {
                throw new RuntimeException("Section not found with ID: " + studentDTO.getSectionId());
            }

            Section section = optionalSection.get();
            student.setSection(section);

            studentRepository.save(student);

        } catch (Exception e) {
            log.error("Error occurred while saving student: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public void updateStudent(StudentDTO studentDTO) {
        log.info("updateStudent");
        try {

            Optional<Student> optionalStudent = studentRepository.findById((int) studentDTO.getStudentId());
            if (!optionalStudent.isPresent()) {
                throw new RuntimeException("Student not found with ID: " + studentDTO.getStudentId());
            }
            Student student = optionalStudent.get();
            Optional<Section> optionalSection = sectionRepository.findById((int) studentDTO.getSectionId());
            if (!optionalSection.isPresent()) {
                throw new RuntimeException("Section not found with ID: " + studentDTO.getSectionId());
            }
            Section section = optionalSection.get();

            student.setStudentName(studentDTO.getStudentName());
            student.setAddress(studentDTO.getAddress());
            student.setSection(section);

            studentRepository.save(student);

        } catch (Exception e) {
            log.error("Error occurred while updating student: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public void removeStudent(long studentId) {
        log.info("removeStudent");
        try {

            Optional<Student> optionalStudent = studentRepository.findById((int) studentId);
            if (!optionalStudent.isPresent()) {
                throw new RuntimeException("Student not found with ID: " + studentId);
            }
            Student student = optionalStudent.get();
            student.setStudentStatus(StudentStatus.INACTIVE);
            studentRepository.save(student);


        } catch (Exception e) {
            log.error("Error occurred while removing student: {}", e.getMessage());
            throw e;
        }
    }
}