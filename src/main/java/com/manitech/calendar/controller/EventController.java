package com.manitech.calendar.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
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
    public Event createEvent(@RequestBody EventDto eventDto, Authentication authentication) {
        User user = userService.findByEmail(authentication.getName());
        Event event = eventMapper.mapToEvent(eventDto);
        return eventService.createEvent(event);
    }

    @GetMapping
    public ResponseEntity<List<Event>> getAllEventsOfUser(Authentication authentication) {
        // Return only events for the authenticated user
        User user = userService.findByEmail(authentication.getName());
        List<Event> events = eventService.getAllEventsOfUser(user.getId());
        return ResponseEntity.ok(events);
    }
    
    @DeleteMapping("/{id}")
    public void deleteEventById(@PathVariable Long id, Authentication authentication) {
        User authUser = userService.findByEmail(authentication.getName());
        eventService.deleteEventById(id, authUser.getId());
    }


//    @GetMapping("/{id}")
//    public List<Event> getEventsByUserId(@PathVariable Long id, Authentication authentication){
//        // ensure request user is same as requested id (optional)
//        User authUser = userService.findByEmail(authentication.getName());
//        if(!authUser.getId().equals(id)){
//            throw new SecurityException("Access denied");
//        }
//        return eventService.getEventsByUserId(id);
//    }
}
