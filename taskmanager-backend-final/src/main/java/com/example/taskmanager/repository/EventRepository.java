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

    List<Event> findByOwner(User owner);

    Optional<Event> findByIdAndOwner(Long id, User owner);

    List<Event> findByOwnerAndCategory(User owner, String category);

    List<Event> findByOwnerAndEventDateTimeBetween(User owner, LocalDateTime start, LocalDateTime end);

    List<Event> findByOwnerAndLocation(User owner, String location);

    List<Event> findByOwnerAndReminderMinutesIsNotNull(User owner);

}