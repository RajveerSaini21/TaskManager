package com.example.taskmanager.repository;

import com.example.taskmanager.model.Note;
import com.example.taskmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByOwner(User owner);
    long countByOwner(User owner);

}
