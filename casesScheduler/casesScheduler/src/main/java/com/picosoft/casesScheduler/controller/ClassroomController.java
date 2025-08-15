package com.picosoft.casesScheduler.controller;

import com.picosoft.casesScheduler.model.Classroom;
import com.picosoft.casesScheduler.model.CourtCase;
import com.picosoft.casesScheduler.model.Slot;
import com.picosoft.casesScheduler.repository.ClassroomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import com.picosoft.casesScheduler.dto.ClassroomAvailabilityDTO;
import com.picosoft.casesScheduler.model.Appointment;

@RestController
@RequestMapping("/api/classrooms")
@CrossOrigin(origins = "*")
public class ClassroomController {
    private ClassroomRepository classroomRepository;

    @Autowired
    public ClassroomController(ClassroomRepository classroomRepository) {
        this.classroomRepository = classroomRepository;
    }

    @GetMapping
    public List<ClassroomAvailabilityDTO> getAllClassrooms() {
        List<Classroom> allClassrooms = classroomRepository.findAll();

        return allClassrooms.stream().map(classroom -> {
            boolean hasAppointments = classroom.getAppointments() != null && !classroom.getAppointments().isEmpty();

            List<CourtCase> cases = classroom.getAppointments() != null ? classroom.getAppointments().stream()
                    .filter(a -> a.getCourtCase() != null)
                    .map(a -> a.getCourtCase())
                    .collect(Collectors.toList()) : java.util.Collections.emptyList();

            return new ClassroomAvailabilityDTO(
                    classroom.getName(),
                    !hasAppointments,
                    "",
                    cases
            );
        }).collect(Collectors.toList());
    }

    @GetMapping("/by-court-and-date")
    public List<ClassroomAvailabilityDTO> getClassroomsByCourtAndDate(
            @RequestParam String courtName,
            @RequestParam String date
    ) {
        System.out.println(">>> [DEBUG] courtName param: " + courtName);
        System.out.println(">>> [DEBUG] date param: " + date);

        LocalDate targetDate = LocalDate.parse(date);
        List<Classroom> allByCourt = classroomRepository.findClassroomsWithAppointmentsByCourtAndDate(courtName, targetDate);

        System.out.println(">>> [DEBUG] Total classrooms found from DB: " + allByCourt.size());
        allByCourt.forEach(c -> {
            System.out.println("    - Classroom: " + c.getName());
            if (c.getAppointments() != null) {
                c.getAppointments().forEach(a -> {
                    System.out.println("        Appointment date: " + a.getDate() + ", slot: " + a.getSlot());
                });
            }
        });

        return allByCourt.stream().flatMap((Classroom classroom) -> {
            List<Appointment> todaysAppointments = classroom.getAppointments() != null
                    ? classroom.getAppointments().stream()
                    .filter(appointment -> appointment.getDate().isEqual(targetDate))
                    .collect(Collectors.toList())
                    : java.util.Collections.emptyList();

            List<Appointment> morningAppointments = todaysAppointments.stream()
                    .filter(a -> a.getSlot() == Slot.MORNING)
                    .collect(Collectors.toList());

            List<Appointment> afternoonAppointments = todaysAppointments.stream()
                    .filter(a -> a.getSlot() == Slot.AFTERNOON)
                    .collect(Collectors.toList());

            ClassroomAvailabilityDTO morningAvailability = new ClassroomAvailabilityDTO(
                    classroom.getName(),
                    morningAppointments.isEmpty(),
                    "الصباحية",
                    morningAppointments.stream()
                            .filter(a -> a.getCourtCase() != null)
                            .map(a -> a.getCourtCase())
                            .collect(Collectors.toList())
            );

            ClassroomAvailabilityDTO afternoonAvailability = new ClassroomAvailabilityDTO(
                    classroom.getName(),
                    afternoonAppointments.isEmpty(),
                    "المسائية",
                    afternoonAppointments.stream()
                            .filter(a -> a.getCourtCase() != null)
                            .map(a -> a.getCourtCase())
                            .collect(Collectors.toList())
            );

            return java.util.stream.Stream.of(morningAvailability, afternoonAvailability);
        }).collect(Collectors.toList());
    }


    @GetMapping("/available")
    public List<Classroom> getAvailableClassrooms(
            @RequestParam String courtName,
            @RequestParam String date,
            @RequestParam String slot
    ) {
        LocalDate targetDate = LocalDate.parse(date);
        Slot targetSlot = Slot.valueOf(slot.toUpperCase());

        List<Classroom> allClassrooms = classroomRepository.findByCourtName(courtName);

        return allClassrooms.stream()
                .filter(classroom -> classroom.getAppointments() == null ||
                        classroom.getAppointments().stream()
                                .noneMatch(appointment -> appointment.getDate().isEqual(targetDate) && appointment.getSlot() == targetSlot))
                .toList();
    }

}
