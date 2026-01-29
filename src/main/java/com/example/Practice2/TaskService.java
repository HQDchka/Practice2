package com.example.Practice2;

import com.example.Practice2.Task;
import com.example.Practice2.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(UUID id) {
        return taskRepository.findById(id);
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public Optional<Task> updateTask(UUID id, Task task) {
        task.setId(id);
        Task saved = taskRepository.save(task);
        return Optional.of(saved);
    }

    public boolean deleteTask(UUID id) {
        return taskRepository.deleteById(id);
    }
}