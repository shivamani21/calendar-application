package com.manitech.calendar.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.manitech.calendar.entity.Event;
import com.manitech.calendar.repository.EventRepository;
import com.manitech.calendar.service.EventService;

@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    public EventServiceImpl(EventRepository eventRepository){
        this.eventRepository = eventRepository;
    }

    public Event createEvent(Event event) {
        boolean hasOverlap = eventRepository.existsOverlappingEvent(
                event.getUser().getId(),
                event.getStartTime(),
                event.getEndTime()
        );

        if (hasOverlap) {
            throw new IllegalArgumentException("Event overlaps with an existing event");
        }

        return eventRepository.save(event);
    }

    @Override
    public List<Event> getAllEventsOfUser(Long userId) {
        return eventRepository.findByUserId(userId);
    }

//    Both getAllEvents and getEventsByUserId returns same!!
    
//    @Override
//    public List<Event> getEventsByUserId(Long userId) {
//        return eventRepository.findByUserId(userId);
//    }
    
    @Override
    public void deleteEventById(Long id, Long userId) {
        Event event = eventRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Event not found"));
        if (!event.getUser().getId().equals(userId)) {
            throw new SecurityException("Access denied");
        }
        eventRepository.delete(event);
    }

}
