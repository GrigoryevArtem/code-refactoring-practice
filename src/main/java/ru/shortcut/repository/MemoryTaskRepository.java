package ru.shortcut.repository;

import jakarta.persistence.EntityNotFoundException;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;
import ru.shortcut.model.Task;

@ConditionalOnProperty(
        name = {"spring.profiles.active"},
        havingValue = "memory",
        matchIfMissing = true
)
@Repository
public class MemoryTaskRepository implements TaskRepository {
    private final Map<Long, Task> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1L);

    public MemoryTaskRepository() {
    }

    public Task save(Task task) {
        long id = this.idGenerator.getAndIncrement();
        task.setId(id);
        this.storage.put(id, task);
        return task;
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable((Task)this.storage.get(id));
    }

    public List<Task> findAll() {
        return this.storage.values().stream().toList();
    }

    public Task update(Task task) {
        if (!this.storage.containsKey(task.getId())) {
            throw new EntityNotFoundException("Не удалось найти задачу с id = " + task.getId());
        } else {
            this.storage.put(task.getId(), task);
            return task;
        }
    }

    public boolean deleteById(Long id) {
        if (!this.storage.containsKey(id)) {
            throw new EntityNotFoundException("Не удалось найти задачу с id = " + id);
        } else {
            this.storage.remove(id);
            return true;
        }
    }

    public List<Task> search(String query, String status) {
        return (List)this.storage.values().stream().filter((task) -> this.matchesQuery(task, query)).filter((task) -> this.matchesStatus(task, status)).sorted(Comparator.comparing(Task::getPriority).reversed().thenComparing(Task::getCreatedAt)).collect(Collectors.toList());
    }

    private boolean matchesQuery(Task task, String query) {
        if (query != null && !query.isBlank()) {
            String lowerQuery = query.toLowerCase();
            return task.getTitle().toLowerCase().contains(lowerQuery) || task.getDescription() != null && task.getDescription().toLowerCase().contains(lowerQuery);
        } else {
            return true;
        }
    }

    private boolean matchesStatus(Task task, String status) {
        return status != null && !status.isBlank() ? task.getStatus().name().equalsIgnoreCase(status) : true;
    }
}
