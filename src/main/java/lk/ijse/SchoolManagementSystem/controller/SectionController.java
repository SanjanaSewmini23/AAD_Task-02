package lk.ijse.SchoolManagementSystem.controller;

import lk.ijse.SchoolManagementSystem.constant.CommonResponse;
import lk.ijse.SchoolManagementSystem.dto.SectionDTO;
import lk.ijse.SchoolManagementSystem.service.SectionService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import static lk.ijse.SchoolManagementSystem.constant.ResponseMessage.SUCCESS_MESSAGE;
import static lk.ijse.SchoolManagementSystem.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v3/sections")
public class SectionController {

    private final SectionService sectionService;

    public SectionController(SectionService sectionService) {
        this.sectionService = sectionService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveSection(@RequestBody SectionDTO sectionDTO) {
        sectionService.saveSection(sectionDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateSection(@RequestBody SectionDTO sectionDTO) {
        sectionService.updateSection(sectionDTO);
        return new CommonResponse(OPERATION_SUCCESS, SUCCESS_MESSAGE);
    }
}
