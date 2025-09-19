package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.EventRepository;
import com.example.taskmanager.repository.NoteRepository;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import com.example.taskmanager.security.UserDetailsImpl;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    private final TaskRepository taskRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final NoteRepository noteRepository;

    public StatsController(TaskRepository taskRepository, EventRepository eventRepository,
                           UserRepository userRepository, NoteRepository noteRepository) {
        this.taskRepository = taskRepository;
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
        this.noteRepository = noteRepository;
    }

    @GetMapping
    public Map<String, Object> stats(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime weekAgo = now.minusDays(7);
        LocalDateTime weekAhead = now.plusDays(7);

        // All tasks
        var allCompletedTasks = taskRepository.findByOwnerAndStatus(user, Task.Status.DONE);
        var allPendingTasks = taskRepository.findByOwnerAndStatus(user, Task.Status.PENDING);

        // Weekly stats based on dueDate
        long completedDueThisWeek = allCompletedTasks.stream()
                .filter(t -> t.getDueDate() != null && !t.getDueDate().isBefore(weekAgo) && !t.getDueDate().isAfter(now))
                .count();

        long pendingDueThisWeek = allPendingTasks.stream()
                .filter(t -> t.getDueDate() != null && !t.getDueDate().isBefore(weekAgo) && !t.getDueDate().isAfter(now))
                .count();

        long completedTasks = allCompletedTasks.size();
        long pendingTasks = allPendingTasks.size();
        long eventsThisWeek = eventRepository.findByOwnerAndEventDateTimeBetween(user, now, weekAhead).size();
        long totalNotes = noteRepository.countByOwner(user);

        return Map.of(
                "completedTasks", completedTasks,
                "pendingTasks", pendingTasks,
                "completedDueThisWeek", completedDueThisWeek,
                "pendingDueThisWeek", pendingDueThisWeek,
                "eventsThisWeek", eventsThisWeek,
                "totalNotes", totalNotes
        );
    }
}
