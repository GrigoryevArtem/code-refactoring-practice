package ru.shortcut.mapper;


import org.mapstruct.Mapper;
import ru.shortcut.controller.response.TaskResponse;
import ru.shortcut.model.Task;


@Mapper(componentModel = "spring")
public interface TaskMapper {

    TaskResponse toResponse(Task task);
}
