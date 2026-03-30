package ru.shortcut.service;


import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.shortcut.controller.request.TaskRequest;
import ru.shortcut.controller.response.TaskResponse;
import ru.shortcut.enums.TaskStatus;
import ru.shortcut.mapper.TaskMapper;
import ru.shortcut.model.Task;
import ru.shortcut.repository.TaskRepository;

import java.time.LocalDateTime;
import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;
    private final TaskMapper mapper;

    @Override
    @Transactional
    public TaskResponse save(TaskRequest task) {
        log.debug("Сохранение задачи с title = {}", task.title());

        Task createdTask = Task.builder()
                .title(task.title())
                .description(task.description())
                .status(TaskStatus.valueOf(task.status().name()))
                .priority(task.priority())
                .createdAt(LocalDateTime.now())
                .build();

        Task newTask = repository.save(createdTask);
        return mapper.toResponse(newTask);
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponse findById(Long id) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Задача не найдена с id = " + id));

        return mapper.toResponse(task);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public TaskResponse update(Long id, TaskRequest task) {
        Task existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Задача не найдена с id = " + id));

        existing.setTitle(task.title());
        existing.setDescription(task.description());
        existing.setStatus(TaskStatus.valueOf(task.status().name()));
        existing.setPriority(task.priority());

        Task updatedTask = repository.update(existing);
        return mapper.toResponse(updatedTask);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!repository.deleteById(id)) {
            throw new EntityNotFoundException("TASK_NOT_FOUND");
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> search(String query, String status) {
        return repository.search(query, status)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}