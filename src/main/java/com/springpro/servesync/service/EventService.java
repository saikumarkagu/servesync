package com.springpro.servesync.service;

import com.springpro.servesync.model.Event;

import java.util.List;
import java.util.Optional;

public interface EventService {
    Event create(Event event);
    Event update(Long id, Event event);
    void delete(Long id);
    List<Event> findAll();
    Optional<Event> findById(Long id);

    List<Event> getUpcomingEvents();
}
