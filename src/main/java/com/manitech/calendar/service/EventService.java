package com.manitech.calendar.service;

import java.util.List;

import com.manitech.calendar.entity.Event;

public interface EventService {
    Event createEvent(Event event);
    List<Event> getAllEvents();
    List<Event> getEventsByUserId(Long userId);
}
