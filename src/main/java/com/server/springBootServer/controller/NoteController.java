package com.server.springBootServer.controller;

import com.server.springBootServer.dto.NoteDTO;
import com.server.springBootServer.model.Note;
import com.server.springBootServer.model.User;
import com.server.springBootServer.service.NoteService;
import com.server.springBootServer.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "*")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @Autowired
    private UserService userService;

    /**
     * Получить все заметки пользователя
     */
    @GetMapping
    public ResponseEntity<?> getUserNotes(@RequestParam Long userId) {
        try {
            List<NoteDTO> notes = noteService.getUserNotes(userId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("notes", notes);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Ошибка при получении заметок");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Создать новую заметку
     */
    @PostMapping
    public ResponseEntity<?> createNote(@RequestBody NoteDTO noteDTO, @RequestParam Long userId) {
        try {
            NoteDTO createdNote = noteService.createNote(noteDTO, userId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Заметка успешно создана");
            response.put("note", createdNote);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Ошибка при создании заметки");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Обновить заметку
     */
    @PutMapping("/{noteId}")
    public ResponseEntity<?> updateNote(
            @PathVariable Long noteId,
            @RequestBody NoteDTO noteDTO,
            @RequestParam Long userId) {

        try {
            NoteDTO updatedNote = noteService.updateNote(noteId, noteDTO, userId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Заметка успешно обновлена");
            response.put("note", updatedNote);

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Ошибка при обновлении заметки");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Удалить заметку
     */
    @DeleteMapping("/{noteId}")
    public ResponseEntity<?> deleteNote(@PathVariable Long noteId, @RequestParam Long userId) {
        try {
            noteService.deleteNote(noteId, userId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Заметка успешно удалена");

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Ошибка при удалении заметки");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Поиск заметок
     */
    @GetMapping("/search")
    public ResponseEntity<?> searchNotes(
            @RequestParam Long userId,
            @RequestParam String query) {

        try {
            List<NoteDTO> notes = noteService.searchNotes(userId, query);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("notes", notes);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Ошибка при поиске заметок");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}