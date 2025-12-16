package com.server.springBootServer.controller;

import com.server.springBootServer.model.LoginRequest;
import com.server.springBootServer.model.RegisterRequest;
import com.server.springBootServer.model.User;
import com.server.springBootServer.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Разрешаем запросы с любого origin
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Регистрация нового пользователя
     * POST /api/auth/register
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
//        System.out.println(registerRequest.getUsername());
//        System.out.println(registerRequest.getEmail());
//        System.out.println(registerRequest.getPassword());
//
//        User user = new User();
//        user.setUsername(registerRequest.getUsername());
//        user.setEmail(registerRequest.getEmail());
//        user.setPassword(registerRequest.getPassword());
//        authService.register(user);

        try {
            // Создаем объект User из DTO
            User user = new User();
            user.setUsername(registerRequest.getUsername());
            user.setEmail(registerRequest.getEmail());
            user.setPassword(registerRequest.getPassword());

            // Вызываем сервис регистрации
            Map<String, Object> response = authService.register(user);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (RuntimeException e) {
            // Обработка ошибок валидации
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            errorResponse.put("error", "VALIDATION_ERROR");

            return ResponseEntity.badRequest().body(errorResponse);

        } catch (Exception e) {
            // Обработка непредвиденных ошибок
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Внутренняя ошибка сервера");
            errorResponse.put("error", "INTERNAL_SERVER_ERROR");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }

    }

    /**
     * Вход пользователя
     * POST /api/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            // Вызываем сервис входа
            Map<String, Object> response = authService.login(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
            );

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            // Обработка ошибок аутентификации
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            errorResponse.put("error", "AUTHENTICATION_ERROR");

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);

        } catch (Exception e) {
            // Обработка непредвиденных ошибок
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Внутренняя ошибка сервера");
            errorResponse.put("error", "INTERNAL_SERVER_ERROR");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
//        return null;
    }

    /**
     * Проверка доступности имени пользователя
     * GET /api/auth/check-username?username={username}
     */
//    @GetMapping("/check-username")
//    public ResponseEntity<?> checkUsername(@RequestParam String username) {
//        try {
//            boolean exists = authService.checkUsernameExists(username);
//
//            Map<String, Object> response = new HashMap<>();
//            response.put("success", true);
//            response.put("available", !exists);
//            response.put("username", username);
//
//            return ResponseEntity.ok(response);
//
//        } catch (Exception e) {
//            Map<String, Object> errorResponse = new HashMap<>();
//            errorResponse.put("success", false);
//            errorResponse.put("message", "Ошибка проверки имени пользователя");
//
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
//        }
//    }


}