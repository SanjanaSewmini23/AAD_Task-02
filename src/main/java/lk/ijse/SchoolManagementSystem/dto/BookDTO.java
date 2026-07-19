package lk.ijse.SchoolManagementSystem.dto;

import lk.ijse.SchoolManagementSystem.enums.BookStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDTO {

    private long bookId;
    private String bookName;

}