package com.Note.demoNoteapp.Repository;

import org.springframework.stereotype.Repository;

import com.Note.demoNoteapp.Entity.Note;
import com.Note.demoNoteapp.Entity.User;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByUser(User user);
}
