package com.picosoft.casesScheduler.repository;

import com.picosoft.casesScheduler.model.Appointment;
import com.picosoft.casesScheduler.model.Classroom;
import com.picosoft.casesScheduler.model.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    boolean existsByClassroomAndDateAndSlot(Classroom classroom, LocalDate date, Slot slot);

    long countByClassroomAndDate(Classroom classroom, LocalDate date);
}
