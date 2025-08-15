package com.picosoft.casesScheduler.repository;

import com.picosoft.casesScheduler.model.Court;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourtRepository extends JpaRepository<Court, Long> {
    Court findByName(String name);
}
