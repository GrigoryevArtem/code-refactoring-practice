//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package ru.shortcut.repository;


import jakarta.persistence.EntityNotFoundException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.shortcut.enums.TaskStatus;
import ru.shortcut.model.Task;


@Repository
@Primary
public class DatabaseTaskRepository implements TaskRepository {
    private final JdbcTemplate jdbcTemplate;

    public DatabaseTaskRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Task save(Task task) {
        this.jdbcTemplate.update("INSERT INTO tasks (title, description, status, priority, created_at) VALUES (?, ?, ?, ?, ?)", new Object[]{task.getTitle(), task.getDescription(), task.getStatus(), task.getPriority(), LocalDateTime.now()});
        Long newId = (Long) this.jdbcTemplate.queryForObject("SELECT MAX(id) FROM tasks", Long.class);
        task.setId(newId);
        return task;
    }

    public Optional<Task> findById(Long id) {
        List<Task> tasks = this.jdbcTemplate.query("SELECT * FROM tasks WHERE id = ?", (ps) -> ps.setLong(1, id), (rs, rowNum) -> this.mapRow(rs));
        return tasks.stream().findFirst();
    }

    private Task mapRow(ResultSet rs) throws SQLException {
        return Task.builder().id(rs.getLong("id")).title(rs.getString("title")).description(rs.getString("description")).status(TaskStatus.valueOf(rs.getString("status"))).priority(rs.getInt("priority")).createdAt(rs.getTimestamp("created_at").toLocalDateTime()).build();
    }

    public List<Task> findAll() {
        return this.jdbcTemplate.query("SELECT * FROM tasks", (rs, rowNum) -> this.mapRow(rs));
    }

    public Task update(Task task) {
        this.findById(task.getId()).orElseThrow(() -> new EntityNotFoundException("Не удалость найти задачу с id = " + task.getId()));
        this.jdbcTemplate.update("UPDATE tasks SET title = ?, description = ?, status = ?, priority = ? WHERE id = ?", new Object[]{task.getId(), task.getDescription(), task.getStatus(), task.getPriority(), task.getId()});
        return task;
    }

    public boolean deleteById(Long id) {
        int rows = this.jdbcTemplate.update("DELETE FROM tasks WHERE id = ?", new Object[]{id});
        return rows > 0;
    }

    public List<Task> search(String query, String status) {
        StringBuilder sql = new StringBuilder("SELECT * FROM tasks WHERE ");
        List<Object> params = new ArrayList();
        if (!query.isBlank()) {
            sql.append("(LOWER(title) LIKE ? OR LOWER(description) LIKE ?)");
            String searchPattern = "%" + query.toLowerCase() + "%";
            params.add(searchPattern);
            params.add(searchPattern);
        }

        if (!status.isBlank()) {
            sql.append(" AND status = ?");
            params.add(status);
        }

        sql.append(" ORDER BY priority DESC, created_at ASC");
        return this.jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) -> this.mapRow(rs));
    }
}
