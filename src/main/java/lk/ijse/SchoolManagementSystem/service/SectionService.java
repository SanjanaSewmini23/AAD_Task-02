package lk.ijse.SchoolManagementSystem.service;

import lk.ijse.SchoolManagementSystem.dto.SectionDTO;

public interface SectionService{
    void saveSection(SectionDTO sectionDTO);
    void updateSection(SectionDTO sectionDTO);
}
