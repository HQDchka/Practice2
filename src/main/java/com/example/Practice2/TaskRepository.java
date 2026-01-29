package com.example.Practice2;

import com.example.Practice2.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class TaskRepository {

    private static final List<Task> tasks = new ArrayList<>();

    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    public Optional<Task> findById(UUID id) {
        return tasks.stream()
                .filter(task -> task.getId() != null && task.getId().equals(id))
                .findFirst();
    }

    public Task save(Task task) {
        if (task.getId() == null) {
            task.setId(UUID.randomUUID());
            tasks.add(task);
        } else {
            findById(task.getId()).ifPresent(existing -> {
                existing.setTitle(task.getTitle());
                existing.setDescription(task.getDescription());
                existing.setCompleted(task.isCompleted());
            });
        }
        return task;
    }

    public boolean deleteById(UUID id) {
        return tasks.removeIf(task -> task.getId() != null && task.getId().equals(id));
    }
}