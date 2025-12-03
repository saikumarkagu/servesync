package com.springpro.servesync.repository;

import com.springpro.servesync.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
