package com.picosoft.casesScheduler.repository;

import com.picosoft.casesScheduler.model.CourtCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CaseRepository extends JpaRepository<CourtCase, Long> {
}
