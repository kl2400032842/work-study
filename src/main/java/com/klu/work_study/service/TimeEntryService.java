package com.klu.work_study.service;
import com.klu.work_study.entity.TimeEntry;
import com.klu.work_study.repository.TimeEntryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TimeEntryService {

    private final TimeEntryRepository timeEntryRepository;

    public TimeEntryService(TimeEntryRepository timeEntryRepository) {
        this.timeEntryRepository = timeEntryRepository;
    }

    public TimeEntry create(TimeEntry entry) {
        return timeEntryRepository.save(entry);
    }

    public List<TimeEntry> getForUserBetween(Long userId, LocalDate start, LocalDate end) {
        return timeEntryRepository.findByUserIdAndWorkDateBetween(userId, start, end);
    }
}