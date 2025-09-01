package com.manitech.calendar.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.manitech.calendar.entity.Event;
import com.manitech.calendar.entity.User;
import com.manitech.calendar.repository.EventRepository;
import com.manitech.calendar.repository.UserRepository;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public EventService(EventRepository eventRepository, UserRepository userRepository) {
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
    } 

    public Event createEvent(Event event) {
        List<Event> conflicts = eventRepository.findConflictingEvents(
            event.getUser().getId(),
            event.getStartTime(),
            event.getEndTime()
        );

        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Event time conflicts with another event for this user!");
        }

        return eventRepository.save(event);
    }


    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }
    
    public List<Event> getEventsByUserId(Long id){
    	User user = userRepository.findById(id)
    	        .orElseThrow(() -> new RuntimeException("User not found"));
    	return eventRepository.getEventsByUserId(user.getId());
    }
}
