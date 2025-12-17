package com.server.springBootServer.controller;



import com.server.springBootServer.dto.TaskDTO;
import com.server.springBootServer.model.Task;
import com.server.springBootServer.model.User;
import com.server.springBootServer.service.TaskService;
//import com.server.springBootServer.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    @Autowired
    private TaskService taskService;

//    @Autowired
//    private UserService userService;

    /**
     * Получить все задачи пользователя
     */
    @GetMapping
    public ResponseEntity<?> getUserTasks(@RequestParam Long userId) {
        try {
            List<TaskDTO> tasks = taskService.getUserTasks(userId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("tasks", tasks);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Ошибка при получении задач");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Создать новую задачу
     */
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody TaskDTO taskDTO, @RequestParam Long userId) {
        try {
            TaskDTO createdTask = taskService.createTask(taskDTO, userId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Задача успешно создана");
            response.put("task", createdTask);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Ошибка при создании задачи");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Обновить задачу
     */
    @PutMapping("/{taskId}")
    public ResponseEntity<?> updateTask(
            @PathVariable Long taskId,
            @RequestBody TaskDTO taskDTO,
            @RequestParam Long userId) {

        try {
            TaskDTO updatedTask = taskService.updateTask(taskId, taskDTO, userId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Задача успешно обновлена");
            response.put("task", updatedTask);

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Ошибка при обновлении задачи");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Удалить задачу
     */
    @DeleteMapping("/{taskId}")
    public ResponseEntity<?> deleteTask(@PathVariable Long taskId, @RequestParam Long userId) {
        try {
            taskService.deleteTask(taskId, userId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Задача успешно удалена");

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Ошибка при удалении задачи");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}