package ru.elf.todolist.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;
import ru.elf.todolist.model.dto.TaskDTO;
import ru.elf.todolist.model.domain.Task;

@Mapper(componentModel = "spring")
public interface TaskMapper {
//    TaskMapper INSTANCE = Mappers.getMapper(TaskMapper.class);

    Task dtoToEntity(TaskDTO dto);
    TaskDTO entityToDto(Task task);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromDto(TaskDTO dto, @MappingTarget Task task);

//    public TaskDTO toDto(Task task) {
//        String title = task.getTitle();
//        boolean completed = task.isCompleted();
//
//        return new TaskDTO(title, completed);
//    }
//
//    public Task toTask(TaskDTO taskCreateDTO) {
//        return new Task(taskCreateDTO.getTitle(), taskCreateDTO.isCompleted());
//    }
}
