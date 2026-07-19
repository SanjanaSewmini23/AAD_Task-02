package lk.ijse.SchoolManagementSystem.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lk.ijse.SchoolManagementSystem.enums.Role;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long userId;
    private String userName;
    @Enumerated(EnumType.STRING)
    private Role role;

}