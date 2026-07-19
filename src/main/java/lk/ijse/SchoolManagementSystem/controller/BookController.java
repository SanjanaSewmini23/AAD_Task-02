package lk.ijse.SchoolManagementSystem.controller;

import lk.ijse.SchoolManagementSystem.constant.CommonResponse;
import lk.ijse.SchoolManagementSystem.dto.BookDTO;
import lk.ijse.SchoolManagementSystem.service.BookService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;


import static lk.ijse.SchoolManagementSystem.constant.ResponseMessage.SUCCESS_MESSAGE;
import static lk.ijse.SchoolManagementSystem.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v3/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveBook(@RequestBody BookDTO bookDTO) {
        bookService.saveBook(bookDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateBook(@RequestBody BookDTO bookDTO) {
        bookService.updateBook(bookDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }
}