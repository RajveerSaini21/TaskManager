//package com.example.taskmanager.controller;
//
//import com.example.taskmanager.model.Task;
//import com.example.taskmanager.model.User;
//import com.example.taskmanager.dto.request.TaskRequest;
//import com.example.taskmanager.repository.TaskRepository;
//import com.example.taskmanager.repository.UserRepository;
//import com.example.taskmanager.security.UserDetailsImpl;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/tasks")
//public class TaskController {
//
//    private final TaskRepository taskRepository;
//    private final UserRepository userRepository;
//
//    public TaskController(TaskRepository taskRepository, UserRepository userRepository) {
//        this.taskRepository = taskRepository;
//        this.userRepository = userRepository;
//    }
//
//    @GetMapping
//    public List<Task> getMyTasks(@AuthenticationPrincipal UserDetailsImpl userDetails,
//                                 @RequestParam(value = "status", required = false) Task.Status status) {
//        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
//        if (status != null) {
//            return taskRepository.findByOwnerAndStatus(user, status);
//        }
//        return taskRepository.findByOwner(user);
//    }
//
//    @PostMapping
//    public Task createTask(@AuthenticationPrincipal UserDetailsImpl userDetails,
//                           @RequestBody TaskRequest request) {
//        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
//
//        Task t = Task.builder()
//                .title(request.getTitle())
//                .description(request.getDescription())
//                .status(request.getStatus() == null ? Task.Status.PENDING : request.getStatus())
//                .dueDate(request.getDueDate())
//                .createdAt(LocalDateTime.now())
//                .owner(user)  // ✅ sets logged-in user as owner
//                .build();
//
//        return taskRepository.save(t);
//    }
//
//    @PutMapping("/{id}")
//    public Task updateTask(@AuthenticationPrincipal UserDetailsImpl userDetails,
//                           @PathVariable Long id,
//                           @RequestBody TaskRequest request) {
//        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
//        Task t = taskRepository.findById(id).orElseThrow();
//
//        if (!t.getOwner().getId().equals(user.getId())) {
//            throw new RuntimeException("Unauthorized");
//        }
//
//        t.setTitle(request.getTitle());
//        t.setDescription(request.getDescription());
//        if (request.getStatus() != null) {
//            t.setStatus(request.getStatus());
//        }
//        t.setDueDate(request.getDueDate());
//
//        return taskRepository.save(t);
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteTask(@AuthenticationPrincipal UserDetailsImpl userDetails,
//                           @PathVariable Long id) {
//        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
//        Task t = taskRepository.findById(id).orElseThrow();
//
//        if (!t.getOwner().getId().equals(user.getId())) {
//            throw new RuntimeException("Unauthorized");
//        }
//
//        taskRepository.delete(t);
//    }
//}


package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import com.example.taskmanager.dto.request.TaskRequest;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import com.example.taskmanager.security.UserDetailsImpl;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskController(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Task> getMyTasks(@AuthenticationPrincipal UserDetailsImpl userDetails,
                                 @RequestParam(value = "status", required = false) Task.Status status) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        if (status != null) {
            return taskRepository.findByOwnerAndStatus(user, status);
        }
        return taskRepository.findByOwner(user);
    }

    @PostMapping
    public Task createTask(@AuthenticationPrincipal UserDetailsImpl userDetails,
                           @RequestBody TaskRequest request) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();

        Task t = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus() == null ? Task.Status.PENDING : request.getStatus())
                .dueDate(request.getDueDate())
                .priority(request.getPriority() == null ? "Low" : request.getPriority())
                .category(request.getCategory() == null ? "Work" : request.getCategory())
                .estimateHours(request.getEstimateHours() == null ? 0 : request.getEstimateHours())
                .createdAt(LocalDateTime.now())
                .owner(user)
                .build();

        return taskRepository.save(t);
    }

    @PutMapping("/{id}")
    public Task updateTask(@AuthenticationPrincipal UserDetailsImpl userDetails,
                           @PathVariable Long id,
                           @RequestBody TaskRequest request) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        Task t = taskRepository.findById(id).orElseThrow();

        if (!t.getOwner().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        t.setTitle(request.getTitle());
        t.setDescription(request.getDescription());
        if (request.getStatus() != null) t.setStatus(request.getStatus());
        t.setDueDate(request.getDueDate());
        t.setPriority(request.getPriority() == null ? t.getPriority() : request.getPriority());
        t.setCategory(request.getCategory() == null ? t.getCategory() : request.getCategory());
        t.setEstimateHours(request.getEstimateHours() == null ? t.getEstimateHours() : request.getEstimateHours());

        return taskRepository.save(t);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@AuthenticationPrincipal UserDetailsImpl userDetails,
                           @PathVariable Long id) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        Task t = taskRepository.findById(id).orElseThrow();

        if (!t.getOwner().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        taskRepository.delete(t);
    }
}
