package com.picosoft.casesScheduler.controller;

import com.picosoft.casesScheduler.model.Classroom;
import com.picosoft.casesScheduler.repository.ClassroomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/courts")
@CrossOrigin(origins = "*")
public class CourtClassroomController {

    
    @Autowired
    private ClassroomRepository classroomRepository;

    @GetMapping("/{courtId}/classrooms")
    public List<Classroom> getClassroomsByCourt(@PathVariable Long courtId) {
        return classroomRepository.findAll().stream()
            .filter(classroom -> classroom.getCourt() != null && 
                   classroom.getCourt().getId().equals(courtId))
            .distinct()
            .sorted((c1, c2) -> {
                if (c1.getSortOrder() != null && c2.getSortOrder() != null) {
                    return c1.getSortOrder().compareTo(c2.getSortOrder());
                }
                return c1.getName().compareTo(c2.getName());
            })
            .collect(Collectors.toList());
    }

    @GetMapping("/{courtId}/classrooms/available")
    public List<Classroom> getAvailableClassroomsByCourt(@PathVariable Long courtId) {
        return classroomRepository.findAll().stream()
            .filter(classroom -> classroom.getCourt() != null && 
                   classroom.getCourt().getId().equals(courtId))
            .distinct()
            .sorted((c1, c2) -> {
                if (c1.getSortOrder() != null && c2.getSortOrder() != null) {
                    return c1.getSortOrder().compareTo(c2.getSortOrder());
                }
                return c1.getName().compareTo(c2.getName());
            })
            .collect(Collectors.toList());
    }
}
