package com.manitech.calendar.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manitech.calendar.dto.EventDto;
import com.manitech.calendar.entity.Event;
import com.manitech.calendar.entity.User;
import com.manitech.calendar.mapper.EventMapper;
import com.manitech.calendar.repository.UserRepository;
import com.manitech.calendar.service.EventService;

@RestController
@RequestMapping("/events")
@CrossOrigin(origins = "http://localhost:5173")
public class EventController {

    private final EventService eventService;
    
    @Autowired
    private EventMapper eventMapper;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public Event createEvent(@RequestBody EventDto eventDto) {
    	Event event=eventMapper.mapToEvent(eventDto);
    	return eventService.createEvent(event);
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }
    
    @GetMapping("/{id}")
    public List<Event> getEventsByUserId(@PathVariable Long id){
    	return eventService.getEventsByUserId(id);
    }
}
