package lk.ijse.SchoolManagementSystem.controller;

import lk.ijse.SchoolManagementSystem.constant.CommonResponse;
import lk.ijse.SchoolManagementSystem.dto.SaveRecordDTO;
import lk.ijse.SchoolManagementSystem.service.RecordService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import static lk.ijse.SchoolManagementSystem.constant.ResponseMessage.SUCCESS_MESSAGE;
import static lk.ijse.SchoolManagementSystem.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v3/records")
public class RecordController {
    private final RecordService recordService;
    public RecordController(RecordService recordService) {
        this.recordService = recordService;
    }
    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveRecord(@RequestBody SaveRecordDTO saveRecordDTO) {
        recordService.saveRecord(saveRecordDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }

    @PatchMapping(value = "v3/{recordId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateRecord(@PathVariable long recordId){
        recordService.updateRecord(recordId);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }
}
