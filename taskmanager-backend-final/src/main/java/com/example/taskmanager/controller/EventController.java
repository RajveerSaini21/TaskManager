//package com.example.taskmanager.controller;
//
//import com.example.taskmanager.model.Event;
//import com.example.taskmanager.dto.request.EventRequest;
//import com.example.taskmanager.repository.EventRepository;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/events")
//public class EventController {
//
//    private final EventRepository eventRepository;
//
//    public EventController(EventRepository eventRepository) {
//        this.eventRepository = eventRepository;
//    }
//
//    @GetMapping
//    public List<Event> getEvents() {
//        return eventRepository.findAll(); // return all events
//    }
//
//    @PostMapping
//    public Event createEvent(@RequestBody EventRequest request) {
//        LocalDateTime dt = request.getEventDateTime() != null
//                ? request.getEventDateTime()
//                : LocalDateTime.now();
//
//        Event e = Event.builder()
//                .title(request.getTitle())
//                .description(request.getDescription())
//                .eventDateTime(dt)
//                .owner(null)
//                .build();
//        return eventRepository.save(e);
//    }
//
//
//    @PutMapping("/{id}")
//    public Event updateEvent(@PathVariable Long id, @RequestBody EventRequest request) {
//        Event e = eventRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Event not found"));
//        e.setTitle(request.getTitle());
//        e.setDescription(request.getDescription());
//        e.setEventDateTime(request.getEventDateTime() != null ? request.getEventDateTime() : e.getEventDateTime());
//        return eventRepository.save(e);
//    }
//
//
//    @DeleteMapping("/{id}")
//    public void deleteEvent(@PathVariable Long id) {
//        Event e = eventRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Event not found"));
//        eventRepository.delete(e);
//    }
//}

package com.example.taskmanager.controller;

import com.example.taskmanager.dto.request.EventRequest;
import com.example.taskmanager.model.Event;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.EventRepository;
import com.example.taskmanager.repository.UserRepository;
import com.example.taskmanager.validation.EventValidator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public EventController(EventRepository eventRepository, UserRepository userRepository) {
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Event> getEvents(Authentication authentication) {
        User owner = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return eventRepository.findByOwner(owner);
    }

    @PostMapping
    public ResponseEntity<Event> createEvent(@RequestBody EventRequest request, Authentication authentication) {
        EventValidator.validate(request);
        User owner = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Event event = Event.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .eventDateTime(request.getEventDateTime())
                .location(request.getLocation())
                .reminderMinutes(request.getReminderMinutes())
                .category(request.getCategory())
                .owner(owner)
                .build();

        Event savedEvent = eventRepository.save(event);
        return new ResponseEntity<>(savedEvent, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Event> updateEvent(@PathVariable Long id, @RequestBody EventRequest request, Authentication authentication) {
        User owner = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id " + id));

        // Authorization check: only the owner can update the event
        if (!event.getOwner().equals(owner)) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setEventDateTime(request.getEventDateTime());
        event.setLocation(request.getLocation());
        event.setReminderMinutes(request.getReminderMinutes());
        event.setCategory(request.getCategory());

        Event updatedEvent = eventRepository.save(event);
        return new ResponseEntity<>(updatedEvent, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id, Authentication authentication) {
        User owner = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id " + id));

        // Authorization check: only the owner can delete the event
        if (!event.getOwner().equals(owner)) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        eventRepository.delete(event);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}