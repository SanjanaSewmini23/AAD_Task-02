package lk.ijse.SchoolManagementSystem.service;

import lk.ijse.SchoolManagementSystem.dto.BookDTO;

public interface BookService {
    void saveBook(BookDTO bookDTO);
    void updateBook(BookDTO bookDTO);
}
