package lk.ijse.SchoolManagementSystem.dto;

import lk.ijse.SchoolManagementSystem.enums.StudentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {

    private long studentId;
    private String studentName;
    private String address;
    private StudentStatus studentStatus;
    private long sectionId;

    public StudentDTO(String studentName, String address, long sectionId) {
        this.studentName = studentName;
        this.address = address;
        this.sectionId = sectionId;
    }
}
