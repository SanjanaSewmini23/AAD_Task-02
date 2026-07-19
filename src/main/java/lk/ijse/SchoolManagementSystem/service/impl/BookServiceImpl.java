package lk.ijse.SchoolManagementSystem.service.impl;

import lk.ijse.SchoolManagementSystem.dto.BookDTO;
import lk.ijse.SchoolManagementSystem.entity.Book;
import lk.ijse.SchoolManagementSystem.enums.BookStatus;
import lk.ijse.SchoolManagementSystem.repository.BookRepository;
import lk.ijse.SchoolManagementSystem.service.BookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void saveBook(BookDTO bookDTO) {
        log.info("saveBook");
        try {

            Book book = new Book();
            book.setBookName(bookDTO.getBookName());
            book.setBookStatus(BookStatus.AVAILABLE);

            bookRepository.save(book);

        } catch (Exception e) {
            log.error("Error occurred while saving book: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public void updateBook(BookDTO bookDTO) {
        log.info("updateBook");
        try {

            Optional<Book> optionalBook = bookRepository.findById((int) bookDTO.getBookId());
            if(!optionalBook.isPresent()){
                log.error("Book not found");
            }
            Book book = optionalBook.get();
            book.setBookName(bookDTO.getBookName());
            bookRepository.save(book);

        } catch (Exception e) {
            log.error("Error occurred while updating book: {}", e.getMessage());
            throw e;
        }
    }
}