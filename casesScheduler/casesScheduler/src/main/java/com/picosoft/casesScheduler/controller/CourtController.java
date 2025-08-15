package com.picosoft.casesScheduler.controller;

import com.picosoft.casesScheduler.model.Court;
import com.picosoft.casesScheduler.repository.CourtRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/courts")
@CrossOrigin(origins = "*")
public class CourtController {

    @Autowired
    private CourtRepository courtRepository;

    @GetMapping
    public List<Court> getAllCourts() {
        return courtRepository.findAll();
    }
}
