package com.manitech.calendar.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.manitech.calendar.dto.EventDto;
import com.manitech.calendar.entity.Event;
import com.manitech.calendar.entity.User;
import com.manitech.calendar.mapper.EventMapper;
import com.manitech.calendar.service.EventService;
import com.manitech.calendar.service.UserService;

@RestController
@RequestMapping("/events")
@CrossOrigin(origins = "http://localhost:5173")
public class EventController {

    private final EventService eventService;
    private final EventMapper eventMapper;
    private final UserService userService;

    public EventController(EventService eventService, EventMapper eventMapper, UserService userService) {
        this.eventService = eventService;
        this.eventMapper = eventMapper;
        this.userService = userService;
    }

    @PostMapping
    public Event createEvent(@RequestBody EventDto eventDto, Principal principal) {
        // principal.getName() returns the username (email) from JWT
        User user = userService.findByEmail(principal.getName());
        Event event = eventMapper.mapToEvent(eventDto);
        event.setUser(user);
        return eventService.createEvent(event);
    }

    @GetMapping
    public ResponseEntity<List<Event>> getAllEvents(Principal principal) {
        // Return only events for the authenticated user
        User user = userService.findByEmail(principal.getName());
        List<Event> events = eventService.getEventsByUserId(user.getId());
        return ResponseEntity.ok(events);
    }


    @GetMapping("/{id}")
    public List<Event> getEventsByUserId(@PathVariable Long id, Principal principal){
        // ensure request user is same as requested id (optional)
        User authUser = userService.findByEmail(principal.getName());
        if(!authUser.getId().equals(id)){
            throw new SecurityException("Access denied");
        }
        return eventService.getEventsByUserId(id);
    }
}
