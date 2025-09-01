package com.manitech.calendar.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.manitech.calendar.dto.EventDto;
import com.manitech.calendar.entity.Event;
import com.manitech.calendar.entity.User;
import com.manitech.calendar.repository.UserRepository;

@Component
public class EventMapper {
	@Autowired
	private UserRepository userRepository;
	
	public Event mapToEvent(EventDto eventDto) {
		User user = userRepository.findById(eventDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
		Event event = new Event();
		event.setTitle(eventDto.getTitle());
    	event.setStartTime(eventDto.getStartTime());
    	event.setEndTime(eventDto.getEndTime());
    	event.setDescription(eventDto.getDescription());
    	event.setUser(user);
    	return event;
	}
}
