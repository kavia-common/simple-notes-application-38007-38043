package com.example.notesbackend.controller;

import com.example.notesbackend.dto.NoteRequest;
import com.example.notesbackend.dto.NoteResponse;
import com.example.notesbackend.service.NoteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * PUBLIC_INTERFACE
 * REST Controller exposing CRUD operations for Notes.
 */
@RestController
@RequestMapping("/api/notes")
@Tag(name = "Notes", description = "CRUD operations for Notes")
public class NotesController {

    private final NoteService service;

    public NotesController(NoteService service) {
        this.service = service;
    }

    /**
     * PUBLIC_INTERFACE
     * GET /api/notes
     * Returns all notes.
     */
    @GetMapping
    @Operation(
            summary = "List notes",
            description = "Retrieve all notes",
            responses = {
                    @ApiResponse(responseCode = "200", description = "List of notes returned")
            }
    )
    public ResponseEntity<List<NoteResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    /**
     * PUBLIC_INTERFACE
     * GET /api/notes/{id}
     * Returns a note by id.
     */
    @GetMapping("/{id}")
    @Operation(
            summary = "Get note by id",
            description = "Retrieve a single note by its id",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Note found"),
                    @ApiResponse(responseCode = "404", description = "Note not found",
                            content = @Content(schema = @Schema(implementation = Object.class)))
            }
    )
    public ResponseEntity<NoteResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    /**
     * PUBLIC_INTERFACE
     * POST /api/notes
     * Creates a new note.
     */
    @PostMapping
    @Operation(
            summary = "Create note",
            description = "Create a new note with title and content",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Note created"),
                    @ApiResponse(responseCode = "400", description = "Validation error",
                            content = @Content(schema = @Schema(implementation = Object.class)))
            }
    )
    public ResponseEntity<NoteResponse> create(@Valid @RequestBody NoteRequest request) {
        NoteResponse created = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * PUBLIC_INTERFACE
     * PUT /api/notes/{id}
     * Updates an existing note.
     */
    @PutMapping("/{id}")
    @Operation(
            summary = "Update note",
            description = "Update the title and content of an existing note",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Note updated"),
                    @ApiResponse(responseCode = "400", description = "Validation error",
                            content = @Content(schema = @Schema(implementation = Object.class))),
                    @ApiResponse(responseCode = "404", description = "Note not found",
                            content = @Content(schema = @Schema(implementation = Object.class)))
            }
    )
    public ResponseEntity<NoteResponse> update(@PathVariable Long id, @Valid @RequestBody NoteRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    /**
     * PUBLIC_INTERFACE
     * DELETE /api/notes/{id}
     * Deletes a note by id.
     */
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete note",
            description = "Delete a note by its id",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Note deleted"),
                    @ApiResponse(responseCode = "404", description = "Note not found",
                            content = @Content(schema = @Schema(implementation = Object.class)))
            }
    )
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
