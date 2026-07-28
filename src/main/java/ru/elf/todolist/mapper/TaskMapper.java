package ru.elf.todolist.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import ru.elf.todolist.model.domain.Task;
import ru.elf.todolist.model.dto.TaskDTO;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    Task dtoToEntity(TaskDTO dto);
    TaskDTO entityToDto(Task task);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromDto(TaskDTO dto, @MappingTarget Task task);
}
