package ru.elf.todolist.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import ru.elf.todolist.mapper.TaskMapper;
import ru.elf.todolist.model.domain.Task;
import ru.elf.todolist.model.dto.TaskDTO;
import ru.elf.todolist.service.TaskService;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    private TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @PostMapping("/add")
    public @ResponseBody Task addTask(@RequestBody @Valid TaskDTO taskDTO) {
        Task task = taskMapper.dtoToEntity(taskDTO);
        return taskService.addTask(task);
    }

    @GetMapping("/{id}")
    public @ResponseBody Task getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    @GetMapping("/search")
    public @ResponseBody List<Task> findTaskByTitle(@RequestParam String title) {
        return taskService.findTaskByTitle(title);
    }

    @DeleteMapping("/{id}")
    public void deleteTaskById(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    @PutMapping("/{id}")
    public @ResponseBody Task updateTask(@PathVariable Long id, @Valid @RequestBody TaskDTO taskDTO) {
        Task task = taskService.getTaskById(id);
        taskMapper.updateFromDto(taskDTO, task);
        taskService.updateTask(task);
        return task;
    }

    @GetMapping
    public Page<Task> getAllTasksPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "true") boolean ascending,
            @RequestParam(required = false) Boolean completed) {

        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        if (completed != null) {
            return taskService.findByCompleted(completed, pageable);
        }
        else {
            return taskService.findAll(pageable);
        }
    }
}
