package com.klu.work_study.repository;

import com.klu.work_study.entity.Task;
import com.klu.work_study.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAssigneeId(Long assigneeId);
    List<Task> findByProjectId(Long projectId);
    List<Task> findByStatus(TaskStatus status);
}