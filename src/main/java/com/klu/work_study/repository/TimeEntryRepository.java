package com.klu.work_study.repository;

import com.klu.work_study.entity.TimeEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TimeEntryRepository extends JpaRepository<TimeEntry, Long> {
    List<TimeEntry> findByUserIdAndWorkDateBetween(Long userId, LocalDate start, LocalDate end);
}