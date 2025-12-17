package com.server.springBootServer.service;


import com.server.springBootServer.dto.TaskDTO;
import com.server.springBootServer.model.Task;
import com.server.springBootServer.model.User;
import com.server.springBootServer.repository.TaskRepository;
import com.server.springBootServer.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    public List<TaskDTO> getUserTasks(Long userId) {
        List<Task> tasks = taskRepository.findByUserId(userId);

        return tasks.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TaskDTO createTask(TaskDTO taskDTO, Long userId) {
        User user = userRepository.findById(userId);
        if (user == null) {
            throw new RuntimeException("Пользователь не найден");
        }

        Task task = new Task();
        task.setTaskText(taskDTO.getTaskText());
        task.setDeadline(taskDTO.getDeadline());
        task.setCompleted(taskDTO.isCompleted());
        task.setUser(user);

        Task savedTask = taskRepository.save(task);
        return convertToDTO(savedTask);
    }

    public TaskDTO updateTask(Long taskId, TaskDTO taskDTO, Long userId) {
        Task task = taskRepository.findByIdAndUserId(taskId, userId);
        if (task == null) {
            throw new RuntimeException("Задача не найдена");
        }

        task.setTaskText(taskDTO.getTaskText());
        task.setDeadline(taskDTO.getDeadline());
        task.setCompleted(taskDTO.isCompleted());

        Task updatedTask = taskRepository.update(task);
        return convertToDTO(updatedTask);
    }

    public void deleteTask(Long taskId, Long userId) {
        Task task = taskRepository.findByIdAndUserId(taskId, userId);
        if (task == null) {
            throw new RuntimeException("Задача не найдена");
        }

        taskRepository.delete(task);
    }

    private TaskDTO convertToDTO(Task task) {
        return new TaskDTO(
                task.getId(),
                task.getTaskText(),
                task.getDeadline(),
                task.isCompleted()
        );
    }
}