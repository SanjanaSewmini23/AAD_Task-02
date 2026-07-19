package lk.ijse.SchoolManagementSystem.entity;


import jakarta.persistence.*;
import lk.ijse.SchoolManagementSystem.enums.StudentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studentId;
    private String studentName;
    private String address;
    @Enumerated(EnumType.STRING)
    private StudentStatus studentStatus;

    @ManyToOne
    private Section section;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Record> recordList;
}