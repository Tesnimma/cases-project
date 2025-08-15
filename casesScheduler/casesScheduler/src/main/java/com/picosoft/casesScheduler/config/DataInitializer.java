package com.picosoft.casesScheduler.config;

import com.picosoft.casesScheduler.model.CourtCase;
import com.picosoft.casesScheduler.model.Classroom;
import com.picosoft.casesScheduler.model.Court;
import com.picosoft.casesScheduler.model.Appointment;
import com.picosoft.casesScheduler.repository.CaseRepository;
import com.picosoft.casesScheduler.repository.CourtRepository;
import com.picosoft.casesScheduler.repository.ClassroomRepository;
import com.picosoft.casesScheduler.repository.AppointmentRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initDatabase(
            CaseRepository caseRepository,
            CourtRepository courtRepository,
            ClassroomRepository classroomRepository,
            AppointmentRepository appointmentRepository
    ) {
        return args -> {
            initializeData(caseRepository, courtRepository, classroomRepository, appointmentRepository);
        };
    }

    @Transactional
    public void initializeData(
            CaseRepository caseRepository,
            CourtRepository courtRepository,
            ClassroomRepository classroomRepository,
            AppointmentRepository appointmentRepository
    ) {
        // === Step 1: Create courts ===
        List<Court> courts = new ArrayList<>();
        courts.add(new Court("المحكمة الابتدائية بتونس", "تونس"));
        courts.add(new Court("محكمة الاستئناف بتونس", "تونس"));
        courts.add(new Court("محكمة التعقيب", "تونس"));
        courts.add(new Court("المحكمة الابتدائية بسوسة", "سوسة"));
        courts.add(new Court("محكمة الاستئناف بسوسة", "سوسة"));
        courts.add(new Court("المحكمة الابتدائية بصفاقس", "صفاقس"));
        courts.add(new Court("محكمة الاستئناف بصفاقس", "صفاقس"));
        courts.add(new Court("المحكمة الابتدائية ببنزرت", "بنزرت"));
        courts.add(new Court("المحكمة الابتدائية بالقيروان", "القيروان"));
        courts.add(new Court("المحكمة الابتدائية بقفصة", "قفصة"));
        courts.add(new Court("المحكمة الابتدائية بمدنين", "مدنين"));
        courts.add(new Court("المحكمة الابتدائية بجندوبة", "جندوبة"));

        // Clear and save fresh
        courtRepository.deleteAll();
        List<Court> savedCourts = courtRepository.saveAll(courts);

        // === Step 2: Create exactly 3 classrooms per court ===
        List<Classroom> classrooms = new ArrayList<>();

        for (Court court : savedCourts) {
            // Initialize the classrooms collection
            if (court.getClassrooms() == null) {
                court.setClassrooms(new ArrayList<>());
            }

            for (int i = 1; i <= 3; i++) {
                String classroomName = "القاعة " + i + " - " + court.getName();

                Classroom classroom = new Classroom();
                classroom.setName(classroomName);
                classroom.setCourt(court);
                classroom.setSortOrder(i);

                classrooms.add(classroom);
                court.getClassrooms().add(classroom);
            }
        }

        classroomRepository.deleteAll();
        classroomRepository.saveAll(classrooms);

        // === Step 3: Create sample cases ===
        List<CourtCase> cases = List.of(
                createCase("نزاع عقاري", "قضية نزاع عقاري بين جارين حول قطعة أرض في حي الزهور",
                        LocalDate.of(2023, 3, 10), savedCourts.get(0),
                        classrooms.stream()
                                .filter(c -> c.getCourt().equals(savedCourts.get(0)))
                                .findFirst().orElse(null)),

                createCase("طلاق", "قضية طلاق بسبب خلافات عائلية مستمرة لأكثر من عامين",
                        LocalDate.of(2022, 11, 5), savedCourts.get(1),
                        classrooms.stream()
                                .filter(c -> c.getCourt().equals(savedCourts.get(1)))
                                .findFirst().orElse(null)),

                createCase("سرقة", "قضية سرقة سيارة من أمام مركز تجاري في العاصمة",
                        LocalDate.of(2023, 2, 14), savedCourts.get(2),
                        classrooms.stream()
                                .filter(c -> c.getCourt().equals(savedCourts.get(2)))
                                .findFirst().orElse(null))
        );

        // === Step 4: Create sample appointments ===
        List<Appointment> allAppointments = new ArrayList<>();
        for (CourtCase courtCase : cases) {
            if (courtCase.getClassroom() != null) {
                Appointment appointmentMorning = new Appointment();
                appointmentMorning.setCourt(courtCase.getCourt());
                appointmentMorning.setCourtCase(courtCase);
                appointmentMorning.setClassroom(courtCase.getClassroom());
                appointmentMorning.setDate(courtCase.getCreatedDate());
                appointmentMorning.setSlot(com.picosoft.casesScheduler.model.Slot.MORNING);

                Appointment appointmentAfternoon = new Appointment();
                appointmentAfternoon.setCourt(courtCase.getCourt());
                appointmentAfternoon.setCourtCase(courtCase);
                appointmentAfternoon.setClassroom(courtCase.getClassroom());
                appointmentAfternoon.setDate(courtCase.getCreatedDate());
                appointmentAfternoon.setSlot(com.picosoft.casesScheduler.model.Slot.AFTERNOON);

                allAppointments.add(appointmentMorning);
                allAppointments.add(appointmentAfternoon);
            }
        }

        classroomRepository.saveAll(classrooms);
        appointmentRepository.saveAll(allAppointments);
        caseRepository.saveAll(cases);

        System.out.println("Initialized data with exactly 3 classrooms per court (no duplicates).");
    }

    private CourtCase createCase(String title, String description, LocalDate date, Court court, Classroom hall) {
        CourtCase c = new CourtCase();
        c.setTitle(title);
        c.setDescription(description);
        c.setCreatedDate(date);
        c.setCourt(court);
        c.setClassroom(hall);
        return c;
    }
}
