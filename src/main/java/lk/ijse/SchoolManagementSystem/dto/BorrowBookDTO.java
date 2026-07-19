package lk.ijse.SchoolManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BorrowBookDTO {

    private long studentId;
    private List<Long> bookIdList;

}
