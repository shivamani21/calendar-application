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

    @Override
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    @Override
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    @Override
    public List<Event> getEventsByUserId(Long userId) {
        return eventRepository.findByUserId(userId);
    }
}
