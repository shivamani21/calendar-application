package com.manitech.calendar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manitech.calendar.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
