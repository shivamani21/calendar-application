package com.manitech.calendar.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.manitech.calendar.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
	@Query("SELECT e FROM Event e WHERE e.user.id = :userId AND " +
		       "e.startTime < :endTime AND e.endTime > :startTime")
		List<Event> findConflictingEvents(
		    @Param("userId") Long userId,
		    @Param("startTime") LocalDateTime startTime,
		    @Param("endTime") LocalDateTime endTime
		);
	
	List<Event> getEventsByUserId(Long userId);
}