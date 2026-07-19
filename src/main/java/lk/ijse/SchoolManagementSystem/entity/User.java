package lk.ijse.SchoolManagementSystem.entity;

import jakarta.persistence.*;
import lk.ijse.SchoolManagementSystem.enums.Role;
import lombok.Data;
@Entity
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String userName;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;
}
