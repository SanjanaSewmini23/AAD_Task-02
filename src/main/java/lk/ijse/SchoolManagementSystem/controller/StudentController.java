package lk.ijse.SchoolManagementSystem.controller;

import lk.ijse.SchoolManagementSystem.constant.CommonResponse;
import lk.ijse.SchoolManagementSystem.dto.StudentDTO;
import lk.ijse.SchoolManagementSystem.service.StudentService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import static lk.ijse.SchoolManagementSystem.constant.ResponseMessage.SUCCESS_MESSAGE;
import static lk.ijse.SchoolManagementSystem.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v3/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveStudent(@RequestBody StudentDTO  studentDTO) {
        studentService.saveStudent(studentDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateStudent(@RequestBody StudentDTO  studentDTO) {
        studentService.updateStudent(studentDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }

    @DeleteMapping(value = "/{studentId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse removeStudent(@PathVariable long studentId) {
        studentService.removeStudent(studentId);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }
}
