package com.Note.demoNoteapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Note.demoNoteapp.Entity.Note;
import com.Note.demoNoteapp.Repository.NoteRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    // Get all notes
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    // Get note by ID
    public Optional<Note> getNoteById(Long id) {
        return noteRepository.findById(id);
    }

    // Create a new note
    public Note createNote(Note note) {
        note.setCreatedAt(LocalDateTime.now());
        return noteRepository.save(note);
    }

    // Update a note
    public Note updateNote(Long id, Note updatedNote) {
        return noteRepository.findById(id).map(note -> {
            note.setTitle(updatedNote.getTitle());
            note.setContent(updatedNote.getContent());
            note.setShared(updatedNote.isShared());
            return noteRepository.save(note);
        }).orElseGet(() -> {
            updatedNote.setId(id);
            updatedNote.setCreatedAt(LocalDateTime.now());
            return noteRepository.save(updatedNote);
        });
    }

    // Delete a note
    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }
}