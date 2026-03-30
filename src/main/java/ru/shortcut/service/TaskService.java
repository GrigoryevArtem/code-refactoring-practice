
package ru.shortcut.service;

import java.util.List;
import ru.shortcut.controller.request.TaskRequest;
import ru.shortcut.controller.response.TaskResponse;

public interface TaskService {
    TaskResponse save(TaskRequest task);

    TaskResponse findById(Long id);

    List<TaskResponse> findAll();

    TaskResponse update(Long id, TaskRequest task);

    void deleteById(Long id);

    List<TaskResponse> search(String query, String status);
}
