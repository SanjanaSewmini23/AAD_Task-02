package lk.ijse.SchoolManagementSystem.service.impl;

import lk.ijse.SchoolManagementSystem.dto.BorrowBookDTO;
import lk.ijse.SchoolManagementSystem.dto.SaveRecordDTO;
import lk.ijse.SchoolManagementSystem.entity.Book;
import lk.ijse.SchoolManagementSystem.entity.Record;
import lk.ijse.SchoolManagementSystem.entity.Student;
import lk.ijse.SchoolManagementSystem.enums.BookStatus;
import lk.ijse.SchoolManagementSystem.repository.BookRepository;
import lk.ijse.SchoolManagementSystem.repository.RecordsRepository;
import lk.ijse.SchoolManagementSystem.repository.StudentRepository;
import lk.ijse.SchoolManagementSystem.service.RecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class RecordServiceImpl implements RecordService {

    private final RecordsRepository recordsRepository;
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;

    public RecordServiceImpl(RecordsRepository recordsRepository, StudentRepository studentRepository, BookRepository bookRepository) {
        this.recordsRepository = recordsRepository;
        this.studentRepository = studentRepository;
        this.bookRepository = bookRepository;
    }

//    @Override
//    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
//    public void borrowBook(BorrowBookDTO bookDTO) {
//        log.info("borrowBook");
//        try {
//
//            Optional<Student> optionalStudent = studentRepository.findById((int) bookDTO.getStudentId());
//            if (!optionalStudent.isPresent()) {
//                throw new RuntimeException("Student not found");
//            }
//
//            Student student = optionalStudent.get();
//            List<Long> bookIdList = bookDTO.getBookIdList();
//
//            for (Long bookId : bookIdList) {
//
//                Optional<Book> optionalBook = bookRepository.findById(Math.toIntExact(bookId));
//
//                if (!optionalBook.isPresent()) {
//                    throw new RuntimeException("Book not found");
//                }
//
//                Book book = optionalBook.get();
//                book.setBookStatus(BookStatus.BORROWED);
//                bookRepository.save(book);
//
//                Record record = new Record();
//                record.setStudent(student);
//                record.setBook(book);
//                recordsRepository.save(record);
//            }
//
//        } catch (Exception e) {
//            log.error("Error in borrowBook: {}", e.getMessage());
//            throw e;
//        }
//    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public void updateRecord(long recordId) {
        Optional<Record> optionalRecord =recordsRepository.findById((int) recordId);
        if(optionalRecord.isEmpty())
            throw new RuntimeException("sorry related record not found");

        Record record = optionalRecord.get();
        record.setReturnDate(LocalDate.now());
        recordsRepository.save(record);

        Book book = record.getBook();
        book.setBookStatus(BookStatus.AVAILABLE);
        bookRepository.save(book);
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public void saveRecord(SaveRecordDTO saveRecordDTO) {
        Record record = new Record();
         Optional<Student> optionalStudent =studentRepository.findById((int) saveRecordDTO.getStudentId());
         if(optionalStudent.isEmpty())
             throw new RuntimeException("sorry related student not found");
         record.setStudent(optionalStudent.get());

        Optional<Book> optionalBook =bookRepository.findById((int) saveRecordDTO.getBookId());
        if(optionalBook.isEmpty())
            throw new RuntimeException("sorry related book not found");
        record.setBook(optionalBook.get());
        record.setBorrowDate(saveRecordDTO.getBorrowDate());
        recordsRepository.save(record);

        Book book = new Book();
        book.setBookStatus(BookStatus.BORROWED);
        bookRepository.save(book);

    }
}