package com.picosoft.casesScheduler.controller;

import com.picosoft.casesScheduler.model.CourtCase;
import com.picosoft.casesScheduler.service.CaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/cases")
public class CaseController {

    private final CaseService caseService;

    @GetMapping
    public ResponseEntity<List<CourtCase>> getAllCases() {
        List<CourtCase> cases = caseService.getAllCases();
        return ResponseEntity.ok(cases);
    }

    @PostMapping
    public ResponseEntity<?> createCase(@RequestBody CaseRequest caseRequest) {
        try {
            java.time.LocalDate createdDate = java.time.LocalDate.parse(caseRequest.getCreatedDate());
            CourtCase createdCase = caseService.createCase(
                    caseRequest.getCourtId(),
                    caseRequest.getClassroomId(),
                    caseRequest.getDescription(),
                    createdDate
            );
            return ResponseEntity.status(201).body(createdCase);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Internal server error");
        }
    }

    public static class CaseRequest {
        private Long courtId;
        private Long classroomId;
        private String description;
        private String createdDate;

        public Long getCourtId() {
            return courtId;
        }

        public void setCourtId(Long courtId) {
            this.courtId = courtId;
        }

        public Long getClassroomId() {
            return classroomId;
        }

        public void setClassroomId(Long classroomId) {
            this.classroomId = classroomId;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getCreatedDate() {
            return createdDate;
        }

        public void setCreatedDate(String createdDate) {
            this.createdDate = createdDate;
        }
    }
}
