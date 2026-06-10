package com.example.event_management.controller;

import org.springframework.ui.Model;
import com.example.event_management.model.Event;
import com.example.event_management.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EventController {
    @Autowired
    private EventService eventService;

    @GetMapping("/create")
    public String showForm(Model model){
        model.addAttribute("event", new Event());
        return "create-event";
    }
    @PostMapping("/save")
    public String saveEvent(@ModelAttribute Event event){
        eventService.addEvent(event);
        return "redirect:/events";
    }
    @GetMapping("/events")
    public String viewEvent(Model model){
        model.addAttribute("events",eventService.getAllEvent());
        return "view-events";

    }
}
