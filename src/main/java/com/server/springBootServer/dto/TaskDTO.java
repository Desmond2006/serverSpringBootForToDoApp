package com.server.springBootServer.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class TaskDTO {
    private Long id;
    private String taskText;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate deadline;

    private boolean completed;

    // Конструкторы
    public TaskDTO() {}

    public TaskDTO(Long id, String taskText, LocalDate deadline, boolean completed) {
        this.id = id;
        this.taskText = taskText;
        this.deadline = deadline;
        this.completed = completed;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTaskText() { return taskText; }
    public void setTaskText(String taskText) { this.taskText = taskText; }

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}