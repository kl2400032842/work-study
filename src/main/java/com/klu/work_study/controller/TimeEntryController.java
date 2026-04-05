package com.klu.work_study.controller;


import com.klu.work_study.entity.TimeEntry;
import com.klu.work_study.service.TimeEntryService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/time-entries")
public class TimeEntryController {

    private final TimeEntryService timeEntryService;

    public TimeEntryController(TimeEntryService timeEntryService) {
        this.timeEntryService = timeEntryService;
    }

    @PostMapping
    public TimeEntry create(@RequestBody TimeEntry entry) {
        return timeEntryService.create(entry);
    }

    @GetMapping("/user/{userId}")
    public List<TimeEntry> getForUserBetween(
            @PathVariable Long userId,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        return timeEntryService.getForUserBetween(userId, start, end);
    }
}