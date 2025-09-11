package com.manitech.calendar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.manitech.calendar.entity.Event;
import com.manitech.calendar.entity.User;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByUser(User user);
    List<Event> findByUserId(Long userId);
}
