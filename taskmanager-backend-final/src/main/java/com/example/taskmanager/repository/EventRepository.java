//package com.example.taskmanager.repository;
//
//import com.example.taskmanager.model.Event;
//import com.example.taskmanager.model.User;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//public interface EventRepository extends JpaRepository<Event, Long> {
//    List<Event> findByOwner(User owner);
//    List<Event> findByOwnerAndEventDateTimeBetween(User owner, LocalDateTime start, LocalDateTime end);
//
//}
//

package com.example.taskmanager.repository;

import com.example.taskmanager.model.Event;
import com.example.taskmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Long> {

    // Find all events for a specific user
    List<Event> findByOwner(User owner);

    // Find a specific event by its ID and the owner
    Optional<Event> findByIdAndOwner(Long id, User owner);

    // Find events by owner and a category
    List<Event> findByOwnerAndCategory(User owner, String category);

    // Find events by owner within a date/time range
    List<Event> findByOwnerAndEventDateTimeBetween(User owner, LocalDateTime start, LocalDateTime end);

    // Find events by owner and location
    List<Event> findByOwnerAndLocation(User owner, String location);

    // Find events by owner and a reminder
    List<Event> findByOwnerAndReminderMinutesIsNotNull(User owner);

}