package com.picosoft.casesScheduler.service;

import com.picosoft.casesScheduler.model.CourtCase;
import com.picosoft.casesScheduler.repository.CaseRepository;
import com.picosoft.casesScheduler.repository.CourtRepository;
import com.picosoft.casesScheduler.repository.ClassroomRepository;
import com.picosoft.casesScheduler.model.Court;
import com.picosoft.casesScheduler.model.Classroom;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CaseService {
    private final CaseRepository caseRepository;
    private final CourtRepository courtRepository;
    private final ClassroomRepository classroomRepository;

    public List<CourtCase> getAllCases(){
        return caseRepository.findAll();
    }

    public CourtCase createCase(Long courtId, Long classroomId, String description, java.time.LocalDate createdDate) {
        Optional<Court> courtOpt = courtRepository.findById(courtId);
        if (courtOpt.isEmpty()) {
            throw new IllegalArgumentException("Invalid courtId: " + courtId);
        }
        Optional<Classroom> classroomOpt = classroomRepository.findById(classroomId);
        if (classroomOpt.isEmpty()) {
            throw new IllegalArgumentException("Invalid classroomId: " + classroomId);
        }

        CourtCase courtCase = new CourtCase();
        courtCase.setCourt(courtOpt.get());
        courtCase.setClassroom(classroomOpt.get());
        courtCase.setDescription(description);
        courtCase.setCreatedDate(createdDate);

        return caseRepository.save(courtCase);
    }
}
