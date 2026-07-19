package lk.ijse.SchoolManagementSystem.service;


import lk.ijse.SchoolManagementSystem.dto.SaveRecordDTO;

public interface RecordService {
    void updateRecord(long recordId);
    void saveRecord(SaveRecordDTO saveRecordDTO);
}
