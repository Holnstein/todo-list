package ru.elf.todolist.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public class TaskDTO {
    private String title;
    @Schema(example = "false", defaultValue = "false")
    private boolean completed;

    public TaskDTO(String title, boolean completed) {
        this.title = title;
        this.completed = completed;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
