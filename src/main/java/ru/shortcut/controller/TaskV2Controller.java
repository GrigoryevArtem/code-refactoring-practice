//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package ru.shortcut.controller;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.shortcut.controller.request.TaskRequest;
import ru.shortcut.controller.response.TaskResponse;
import ru.shortcut.service.TaskService;

@RestController
@RequestMapping({"/v2/tasks"})
public class TaskV2Controller {
    private final TaskService taskService;

    public TaskV2Controller(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping({"/search"})
    public ResponseEntity<List<TaskResponse>> search(@RequestParam(name = "query",required = false) String query, @RequestParam(name = "status",required = false) String status) {
        List<TaskResponse> tasks = this.taskService.search(query, status);
        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@RequestBody @Valid TaskRequest request) {
        TaskResponse task = this.taskService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    @GetMapping({"/{id}"})
    public ResponseEntity<TaskResponse> getTask(@PathVariable Long id) {
        TaskResponse task = this.taskService.findById(id);
        return ResponseEntity.ok(task);
    }

    @PutMapping({"/{id}"})
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @RequestBody TaskRequest request) {
        TaskResponse task = this.taskService.save(request);
        return ResponseEntity.ok(task);
    }

    @DeleteMapping({"/{id}"})
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        this.taskService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        List<TaskResponse> tasks = this.taskService.findAll();
        return ResponseEntity.ok(tasks);
    }
}
