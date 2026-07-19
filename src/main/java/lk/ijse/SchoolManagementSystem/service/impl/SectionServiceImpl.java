package lk.ijse.SchoolManagementSystem.service.impl;

import lk.ijse.SchoolManagementSystem.dto.SectionDTO;
import lk.ijse.SchoolManagementSystem.entity.Section;
import lk.ijse.SchoolManagementSystem.repository.SectionRepository;
import lk.ijse.SchoolManagementSystem.service.SectionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;

import java.util.Optional;

@Service
@Slf4j
public class SectionServiceImpl implements SectionService {

    private final SectionRepository sectionRepository;

    public SectionServiceImpl(SectionRepository sectionRepository) {
        this.sectionRepository = sectionRepository;
    }

    @Override
    public void saveSection(SectionDTO sectionDTO) {
        log.info("Saving section");
        try {

            Section section = new Section();
            section.setSectionName(sectionDTO.getSectionName());

            sectionRepository.save(section);

        } catch (Exception e) {
            log.error("Error saving section: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public void updateSection(SectionDTO sectionDTO) {
        log.info("Updating section");
        try {

            Optional<Section> optionalSection = sectionRepository.findById((int) sectionDTO.getSectionId());
            if(!optionalSection.isPresent()) {
                throw new RuntimeException("Section not found with id: " + sectionDTO.getSectionId());
            }
            Section section = optionalSection.get();
            section.setSectionName(sectionDTO.getSectionName());
            sectionRepository.save(section);

        } catch (Exception e) {
            log.error("Error updating section: {}", e.getMessage());
            throw e;
        }
    }
}