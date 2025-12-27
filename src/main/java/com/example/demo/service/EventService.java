package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Event;
import com.example.demo.repository.EventRepository;

@Service
public class EventService {
	
	@Autowired
	private EventRepository eventrepo;
      
	public Event addEvent(Event event)
	{
		return eventrepo.save(event);
	    
	}
	
	 public List<Event> getAll()
	 {
		return eventrepo.findAll();
		 
	 }
	 
	 public Event getById(int id)
	 {
		 return eventrepo.getById(id);
	 }
	 
	  
	 public List<Event> getByEventName(String eName)
	 {
		 List<Event> names = eventrepo.findAll();
		 List<Event> list1 = new ArrayList<>();
		 for(Event e:names)
		 {
			 if(e.getEventName().equalsIgnoreCase(eName))
			 {
				 list1.add(e);
			 }
		 }
		 return list1;
	 }
	 public List<Event> getByEventLocation(String location)
	 {
		 List<Event> names = eventrepo.findAll();
		 List<Event> list1 = new ArrayList<>();
		 for(Event e:names)
		 {
			 if(e.getEventLocation().equalsIgnoreCase(location))
			 {
				 list1.add(e);
			 }
		 }
		 return list1;
	 }
	 
	 public Event updateEvent(Event e,int id)
	 {
		 Event e1 = eventrepo.getById(id);
		 
		 if(e!=null)
		 {
			 e1.setEventName(e.getEventName());
			 e1.setEventLocation(e.getEventLocation());
			 e1.setEventOrganizer(e.getEventOrganizer());
			 e1.setEventType(e.getEventType());
			 eventrepo.save(e1);
			 return e1;
		 }
		 else {
			 return null;
		 }
	 }
	 public List<Event> getByEventStatus(String status)
	 {
		 List<Event> names = eventrepo.findAll();
		 List<Event> list1 = new ArrayList<>();
		 for(Event e:names)
		 {
			 if(e.getEventStatus().equalsIgnoreCase(status))
			 {
				 list1.add(e);
			 }
		 }
		 return list1;
	 }
	 public List<Event> getByEventType(String type)
	 {
		 List<Event> names = eventrepo.findAll();
		 List<Event> list1 = new ArrayList<>();
		 for(Event e:names)
		 {
			 if(e.getEventType().equalsIgnoreCase(type))
			 {
				 list1.add(e);
			 }
		 }
		 return list1;
	 }
	 
	 public boolean deleteEvent(int id)
	 {
		 Event e1 = eventrepo.getById(id);
		 if(e1!=null)
		 {
			 eventrepo.delete(e1);
			 return true;
		 }
		 else return false;
	 }
	 
}
