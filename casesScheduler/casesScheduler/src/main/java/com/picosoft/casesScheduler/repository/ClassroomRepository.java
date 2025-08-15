package com.picosoft.casesScheduler.repository;

import com.picosoft.casesScheduler.model.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
    List<Classroom> findByCourtName(String courtName);
    
    @Query("SELECT DISTINCT c FROM Classroom c " +
            "LEFT JOIN FETCH c.appointments a " +
            "WHERE c.courtName = :courtName AND (a IS NULL OR a.date = :date)")
    List<Classroom> findClassroomsWithAppointmentsByCourtAndDate(@Param("courtName") String courtName,
                                                                 @Param("date") LocalDate date);

    @Query("SELECT DISTINCT c FROM Classroom c WHERE c.court.id = :courtId ORDER BY c.sortOrder ASC")
    List<Classroom> findByCourtId(@Param("courtId") Long courtId);
}
