package ru.shortcut.repository;


import java.util.List;
import java.util.Optional;

import ru.shortcut.model.Task;


public interface TaskRepository {
    Task save(Task task);

    Optional<Task> findById(Long id);

    List<Task> findAll();

    Task update(Task task);

    boolean deleteById(Long id);

    List<Task> search(String query, String status);
}
