package lk.ijse.SchoolManagementSystem.service;

import lk.ijse.SchoolManagementSystem.dto.UserDTO;
import java.util.List;

public interface UserService {
    void saveEmployee(UserDTO userDTO);
    List<UserDTO> getAllEmployees();
    UserDTO getEmployeeDetail(long id);
    void updateEmployee(UserDTO userDTO);
}