package com.manitech.calendar.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.manitech.calendar.entity.Event;
import com.manitech.calendar.entity.User;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByUserId(Long userId);
    
    @Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END " +
            "FROM Event e " +
            "WHERE e.user.id = :userId " +
            "AND ((:startTime < e.endTime) AND (:endTime > e.startTime))")
     boolean existsOverlappingEvent(@Param("userId") Long userId,
                                    @Param("startTime") LocalDateTime startTime,
                                    @Param("endTime") LocalDateTime endTime);
}
