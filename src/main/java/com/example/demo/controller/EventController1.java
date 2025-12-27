package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entity.Event;
import com.example.demo.service.EventService;

@Controller
@RequestMapping("/events")
public class EventController1 {

    @Autowired
    private EventService eventService;

    @PostMapping("/create")
    public String createEvent(Event event) {
        eventService.addEvent(event);
        return "redirect:/Events.html";
    }
}


