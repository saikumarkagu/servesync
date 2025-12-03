package com.springpro.servesync.controller;

import com.springpro.servesync.model.Event;
import com.springpro.servesync.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class VolunteerController {

    @Autowired
    private EventService eventService;

    @GetMapping("/volunteer/events")
    public String browseEvents(Model model) {
        List<Event> events = eventService.getUpcomingEvents(); // or findAll()
        model.addAttribute("events", events);
        return "volunteer/events";
    }
}

