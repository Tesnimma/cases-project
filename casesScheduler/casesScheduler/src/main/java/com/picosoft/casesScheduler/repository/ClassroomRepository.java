package com.picosoft.casesScheduler.repository;

import com.picosoft.casesScheduler.model.Classroom;
import com.picosoft.casesScheduler.model.Slot;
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
            "WHERE c.court.id = :courtId " +
            "ORDER BY c.sortOrder ASC")
    List<Classroom> findByCourtIdWithAppointments(@Param("courtId") Long courtId);


    @Query("SELECT DISTINCT c FROM Classroom c WHERE c.court.id = :courtId ORDER BY c.sortOrder ASC")
    List<Classroom> findByCourtId(@Param("courtId") Long courtId);

    @Query("SELECT c FROM Classroom c WHERE c.court.id = :courtId " +
            "AND NOT EXISTS (SELECT a FROM Appointment a WHERE a.classroom = c AND a.date = :date AND a.slot = :slot)")
    List<Classroom> findAvailableClassrooms(@Param("courtId") Long courtId, 
                                          @Param("date") LocalDate date, 
                                          @Param("slot") Slot slot);
}
