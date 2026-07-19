package lk.ijse.SchoolManagementSystem.repository;

import lk.ijse.SchoolManagementSystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student,Integer> {
}
