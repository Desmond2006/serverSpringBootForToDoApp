package com.server.springBootServer.service;

import com.server.springBootServer.model.User;
import com.server.springBootServer.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;


@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
//
    public Map<String, Object> register(User user) {
        // Проверяем существование пользователя
        if (userRepository.findByUsername(user.getUsername()) == null){
            userRepository.save(user);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Пользователь успешно зарегистрирован");
            response.put("user", createUserResponse(user));
            return response;

        }else{
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Пользователь с таким именем уже есть ");
            return response;
        }
//
//
//        // Сохраняем пользователя
//        User savedUser = userRepository.save(user);
//
//        // Создаем ответ
//        Map<String, Object> response = new HashMap<>();
//        response.put("success", true);
//        response.put("message", "Пользователь успешно зарегистрирован");
//        response.put("user", createUserResponse(savedUser));
//
//        return response;
//        userRepository.save(user);
//        return null;
    }

    public Map<String, Object> login(String username, String password) {
        // Находим пользователя
        User user = userRepository.findByUsername(username);
        if(user == null){
            // Создаем ответ с данными пользователя
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Пользователь не существует");
            return response;
        }

        // Проверяем пароль
        if (!password.equals(user.getPassword())) {
            System.out.println(password + "----" + user.getPassword());
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Неверный пароль");
            return response;
        }

        // Создаем ответ с данными пользователя
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Вход выполнен успешно");
        response.put("user", createUserResponse(user));

        return response;
    }

    private Map<String, Object> createUserResponse(User user) {
        Map<String, Object> userResponse = new HashMap<>();
        userResponse.put("id", user.getId());
        userResponse.put("username", user.getUsername());
        userResponse.put("email", user.getEmail());
        return userResponse;
    }

}
