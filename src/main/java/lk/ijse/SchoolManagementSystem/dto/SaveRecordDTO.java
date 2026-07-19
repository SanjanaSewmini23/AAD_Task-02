package lk.ijse.SchoolManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaveRecordDTO {
//    private long id;
//    private LocalDate borrowDate;
//    private LocalDate returnDate;

    private long studentId;
    private long bookId;
    private LocalDate borrowDate;
}
