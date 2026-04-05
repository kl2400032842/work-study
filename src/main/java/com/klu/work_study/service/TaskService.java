package com.klu.work_study.service;


import com.klu.work_study.entity.Task;
import com.klu.work_study.entity.TaskStatus;
import com.klu.work_study.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAll() {
        return taskRepository.findAll();
    }

    public Task getById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public Task create(Task task) {
        return taskRepository.save(task);
    }

    public Task update(Long id, Task updated) {
        Task existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setDueDate(updated.getDueDate());
        existing.setAssignee(updated.getAssignee());
        existing.setProject(updated.getProject());
        return taskRepository.save(existing);
    }

    public void delete(Long id) {
        taskRepository.deleteById(id);
    }

    public Task updateStatus(Long id, TaskStatus status) {
        Task task = getById(id);
        task.setStatus(status);
        return taskRepository.save(task);
    }

    public List<Task> getByAssignee(Long userId) {
        return taskRepository.findByAssigneeId(userId);
    }
}