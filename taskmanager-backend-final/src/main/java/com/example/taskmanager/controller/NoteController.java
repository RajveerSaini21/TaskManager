//package com.example.taskmanager.controller;
//
//import com.example.taskmanager.model.Note;
//import com.example.taskmanager.dto.request.NoteRequest;
//import com.example.taskmanager.repository.NoteRepository;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/notes")
//public class NoteController {
//
//    private final NoteRepository noteRepository;
//
//    public NoteController(NoteRepository noteRepository) {
//        this.noteRepository = noteRepository;
//    }
//
//    @GetMapping
//    public List<Note> getNotes() {
//        return noteRepository.findAll(); // return all notes
//    }
//
//    @PostMapping
//    public Note createNote(@RequestBody NoteRequest request) {
//        Note n = Note.builder()
//                .title(request.getTitle())
//                .content(request.getContent())
//                .createdAt(LocalDateTime.now())
//                .owner(null) // no owner, authentication removed
//                .build();
//        return noteRepository.save(n);
//    }
//
//    @PutMapping("/{id}")
//    public Note updateNote(@PathVariable Long id, @RequestBody NoteRequest request) {
//        Note n = noteRepository.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
//        n.setTitle(request.getTitle());
//        n.setContent(request.getContent());
//        return noteRepository.save(n);
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteNote(@PathVariable Long id) {
//        Note n = noteRepository.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
//        noteRepository.delete(n);
//    }
//}


//package com.example.taskmanager.controller;
//
//import com.example.taskmanager.dto.request.NoteRequest;
//import com.example.taskmanager.model.Note;
//import com.example.taskmanager.model.User;
//import com.example.taskmanager.repository.NoteRepository;
//import com.example.taskmanager.repository.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/notes")
//@RequiredArgsConstructor
//public class NoteController {
//
//    private final NoteRepository noteRepository;
//    private final UserRepository userRepository;
//
//    // ✅ Create Note
//    @PostMapping
//    public ResponseEntity<?> createNote(@RequestBody NoteRequest request) {
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//
//        if (auth == null || !auth.isAuthenticated()) {
//            return ResponseEntity.status(401).body("Failed to create note. Make sure you are authenticated.");
//        }
//
//        String username = auth.getName();
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        Note note = Note.builder()
//                .title(request.getTitle())
//                .content(request.getContent())
//                .createdAt(LocalDateTime.now())
//                .owner(user)
//                .build();
//
//        Note savedNote = noteRepository.save(note);
//        return ResponseEntity.ok(savedNote);
//    }
//
//    // ✅ Get All Notes of Logged-in User
//    @GetMapping
//    public ResponseEntity<?> getNotes() {
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//
//        if (auth == null || !auth.isAuthenticated()) {
//            return ResponseEntity.status(401).body("Make sure you are authenticated.");
//        }
//
//        String username = auth.getName();
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        List<Note> notes = noteRepository.findByOwner(user);
//        return ResponseEntity.ok(notes);
//    }
//}


//package com.example.taskmanager.controller;
//
//import com.example.taskmanager.dto.request.NoteRequest;
//import com.example.taskmanager.model.Note;
//import com.example.taskmanager.model.User;
//import com.example.taskmanager.repository.NoteRepository;
//import com.example.taskmanager.repository.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/notes")
//@RequiredArgsConstructor
//public class NoteController {
//
//    private final NoteRepository noteRepository;
//    private final UserRepository userRepository;
//
//    @PostMapping
//    public ResponseEntity<Note> createNote(@RequestBody NoteRequest request, Authentication authentication) {
//        String username = authentication.getName();
//        User owner = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        Note note = Note.builder()
//                .title(request.getTitle())
//                .content(request.getContent())
//                .category(request.getCategory())
//                .createdAt(LocalDateTime.now())
//                .owner(owner)
//                .build();
//
//        return ResponseEntity.ok(noteRepository.save(note));
//    }
//
//    @GetMapping
//    public ResponseEntity<?> getNotes(Authentication authentication) {
//        String username = authentication.getName();
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        return ResponseEntity.ok(noteRepository.findByOwner(user));
//    }
//
//
//    @GetMapping
//    public ResponseEntity<?> getNotes() {
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//
//        if (auth == null || !auth.isAuthenticated()) {
//            return ResponseEntity.status(401).body("Make sure you are authenticated.");
//        }
//
//        String username = auth.getName();
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        List<Note> notes = noteRepository.findByOwner(user); // fetch notes per user
//        return ResponseEntity.ok(notes);
//    }
//}

package com.example.taskmanager.controller;

import com.example.taskmanager.dto.request.NoteRequest;
import com.example.taskmanager.dto.response.NoteResponse;
import com.example.taskmanager.model.Note;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.NoteRepository;
import com.example.taskmanager.security.UserDetailsImpl;
import com.example.taskmanager.validation.NoteValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteRepository noteRepository;

    @GetMapping
    public ResponseEntity<List<NoteResponse>> getNotes(Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userDetails.getUser();

        List<NoteResponse> notes = noteRepository.findByOwner(user).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(notes);
    }

    @PostMapping
    public ResponseEntity<NoteResponse> createNote(@RequestBody NoteRequest request, Authentication authentication) {
        NoteValidator.validate(request);
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userDetails.getUser();

        Note note = Note.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .category(request.getCategory())
                .pinned(request.isPinned())
                .createdAt(LocalDateTime.now())
                .owner(user)
                .build();

        Note savedNote = noteRepository.save(note);
        return ResponseEntity.ok(toResponse(savedNote));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteResponse> updateNote(@PathVariable Long id,
                                                   @RequestBody NoteRequest request,
                                                   Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userDetails.getUser();

        Note note = noteRepository.findById(id)
                .filter(n -> n.getOwner().getId().equals(user.getId()))
                .orElseThrow(() -> new RuntimeException("Note not found or not yours"));

        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        note.setCategory(request.getCategory());
        note.setPinned(request.isPinned());

        Note updated = noteRepository.save(note);
        return ResponseEntity.ok(toResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNote(@PathVariable Long id, Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userDetails.getUser();

        Note note = noteRepository.findById(id)
                .filter(n -> n.getOwner().getId().equals(user.getId()))
                .orElseThrow(() -> new RuntimeException("Note not found or not yours"));

        noteRepository.delete(note);
        return ResponseEntity.ok("Note deleted successfully");
    }

    // Convert Note entity to DTO
    private NoteResponse toResponse(Note note) {
        return new NoteResponse(
                note.getId(),
                note.getTitle(),
                note.getContent(),
                note.getCategory(),
                note.isPinned(),
                note.getCreatedAt(),
                note.getOwner().getUsername() // just send username
        );
    }
}
