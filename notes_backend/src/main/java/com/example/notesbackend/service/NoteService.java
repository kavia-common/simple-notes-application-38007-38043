package com.example.notesbackend.service;

import com.example.notesbackend.dto.NoteRequest;
import com.example.notesbackend.dto.NoteResponse;
import com.example.notesbackend.exception.NotFoundException;
import com.example.notesbackend.model.Note;
import com.example.notesbackend.repository.NoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * PUBLIC_INTERFACE
 * Service layer for Note CRUD operations.
 */
@Service
@Transactional
public class NoteService {

    private final NoteRepository repository;

    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }

    // PUBLIC_INTERFACE
    public List<NoteResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // PUBLIC_INTERFACE
    public NoteResponse getById(Long id) {
        Note note = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Note with id " + id + " not found"));
        return toResponse(note);
    }

    // PUBLIC_INTERFACE
    public NoteResponse create(NoteRequest request) {
        Note note = new Note();
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        Note saved = repository.save(note);
        return toResponse(saved);
    }

    // PUBLIC_INTERFACE
    public NoteResponse update(Long id, NoteRequest request) {
        Note note = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Note with id " + id + " not found"));
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        Note saved = repository.save(note);
        return toResponse(saved);
    }

    // PUBLIC_INTERFACE
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Note with id " + id + " not found");
        }
        repository.deleteById(id);
    }

    private NoteResponse toResponse(Note note) {
        return new NoteResponse()
                .setId(note.getId())
                .setTitle(note.getTitle())
                .setContent(note.getContent())
                .setCreatedAt(note.getCreatedAt())
                .setUpdatedAt(note.getUpdatedAt());
    }
}
