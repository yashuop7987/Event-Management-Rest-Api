package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Event;
import com.example.demo.service.EventService;

@RestController
@RequestMapping("/events")
public class EventController {
	@Autowired
    private EventService eventservice;
	
	@PostMapping("/createEvent")
	public ResponseEntity<?> addEvent(@RequestBody Event event)
	{
		Event e = eventservice.addEvent(event);
		if(e!=null)
		{
			return ResponseEntity.status(201).body(e);
		}
		return ResponseEntity.status(204).body("invalid parameters");
	}
	
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Event>> getAllEvents()
	{
		List<Event> list = eventservice.getAll();
		if(list!=null)
		{
			return ResponseEntity.status(200).body(list);
		}
		return ResponseEntity.status(204).body(null);
	}
	
	@GetMapping("/event/{id}")
	public ResponseEntity<Event> getById(@PathVariable int id)
	{
		Event e = eventservice.getById(id);
		if(e!=null)
		{
			return ResponseEntity.status(200).body(e);
		}
		return ResponseEntity.status(404).body(null);
	}
	
	@GetMapping("/event/{eventName}")
	public ResponseEntity<List<Event>> getByEventName(@PathVariable String eventName )
	{
	     
		List<Event> list = eventservice.getByEventName(eventName);
		if(list!=null)
		{
			return ResponseEntity.status(200).body(list);
		}
		else {
			return ResponseEntity.status(204).body(null);
		}
	}
	@GetMapping("/event/{eventLocation}")
	public ResponseEntity<List<Event>> getByEventLocation(@PathVariable String eventLocation )
	{
	     
		List<Event> list = eventservice.getByEventLocation(eventLocation);
		if(list!=null)
		{
			return ResponseEntity.status(200).body(list);
		}
		else {
			return ResponseEntity.status(204).body(null);
		}
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<Event> updateEvent(@RequestBody Event e,int id)
	{
		Event e2=eventservice.updateEvent(e, id);
		
		if(e2!=null)
		{
			return ResponseEntity.status(200).body(null);
		}
		return ResponseEntity.status(404).body(null);
	}
	
	@GetMapping("/event/{eventStatus}")
	public ResponseEntity<List<Event>> getByEventStatus(@PathVariable String eventStatus )
	{
	     
		List<Event> list = eventservice.getByEventStatus(eventStatus);
		if(list!=null)
		{
			return ResponseEntity.status(200).body(list);
		}
		else {
			return ResponseEntity.status(204).body(null);
		}
	}
	@GetMapping("/event/{eventType}")
	public ResponseEntity<List<Event>> getByEventType(@PathVariable String eventType )
	{
	     
		List<Event> list = eventservice.getByEventType(eventType);
		if(list!=null)
		{
			return ResponseEntity.status(200).body(list);
		}
		else {
			return ResponseEntity.status(204).body(null);
		}
	}
	
	@DeleteMapping("/event/{id}")
	public ResponseEntity<?> deleteEvent(@PathVariable int id)
	{   if(eventservice.deleteEvent(id))
	{
		return ResponseEntity.status(200).body("deleted");
	}else {
		return ResponseEntity.status(404).body("not exists");
	}
		
	}
	
	
	
}
