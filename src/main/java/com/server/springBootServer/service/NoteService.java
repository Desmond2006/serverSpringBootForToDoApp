package com.server.springBootServer.service;

import com.server.springBootServer.dto.NoteDTO;
import com.server.springBootServer.model.Note;
import com.server.springBootServer.model.User;
import com.server.springBootServer.repository.NoteRepository;
import com.server.springBootServer.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private UserRepository userRepository;

    public List<NoteDTO> getUserNotes(Long userId) {
        List<Note> notes = noteRepository.findByUserId(userId);

        return notes.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public NoteDTO createNote(NoteDTO noteDTO, Long userId) {
        User user = userRepository.findById(userId);
        if (user == null) {
            throw new RuntimeException("Пользователь не найден");
        }

        Note note = new Note();
        note.setTitle(noteDTO.getTitle());
        note.setContent(noteDTO.getContent());
        note.setUser(user);

        Note savedNote = noteRepository.save(note);
        return convertToDTO(savedNote);
    }

    public NoteDTO updateNote(Long noteId, NoteDTO noteDTO, Long userId) {
        Note note = noteRepository.findByIdAndUserId(noteId, userId);
        if (note == null) {
            throw new RuntimeException("Заметка не найдена");
        }

        note.setTitle(noteDTO.getTitle());
        note.setContent(noteDTO.getContent());

        Note updatedNote = noteRepository.update(note);
        return convertToDTO(updatedNote);
    }

    public void deleteNote(Long noteId, Long userId) {
        Note note = noteRepository.findByIdAndUserId(noteId, userId);
        if (note == null) {
            throw new RuntimeException("Заметка не найдена");
        }

        noteRepository.delete(note);
    }

    public List<NoteDTO> searchNotes(Long userId, String query) {
        List<Note> notes = noteRepository.searchByTitleOrContent(userId, query);

        return notes.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private NoteDTO convertToDTO(Note note) {
        return new NoteDTO(
                note.getId(),
                note.getTitle(),
                note.getContent(),
                note.getCreatedAt(),
                note.getUpdatedAt()
        );
    }
}