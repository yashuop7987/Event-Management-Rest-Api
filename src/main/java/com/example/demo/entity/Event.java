package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="event_data")
public class Event {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO) 
	private int id;
	private String eventName;
	private String eventOrganizer;
	private String eventType;
	private String eventLocation;
	private double ticketPrice;
	private String eventStatus;
	public Event()
	{
		
	}
	public Event(int id, String eventName, String eventOrganizer, String eventType, String eventLocation,
			double ticketPrice, String eventStatus) {
		super();
		this.id = id;
		this.eventName = eventName;
		this.eventOrganizer = eventOrganizer;
		this.eventType = eventType;
		this.eventLocation = eventLocation;
		this.ticketPrice = ticketPrice;
		this.eventStatus = eventStatus;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEventName() {
		return eventName;
	}
	public void setEventName(String eventName) {
		this.eventName = eventName;
	}
	public String getEventOrganizer() {
		return eventOrganizer;
	}
	public void setEventOrganizer(String eventOrganizer) {
		this.eventOrganizer = eventOrganizer;
	}
	public String getEventType() {
		return eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}
	public String getEventLocation() {
		return eventLocation;
	}
	public void setEventLocation(String eventLocation) {
		this.eventLocation = eventLocation;
	}
	public double getTicketPrice() {
		return ticketPrice;
	}
	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}
	public String getEventStatus() {
		return eventStatus;
	}
	public void setEventStatus(String eventStatus) {
		this.eventStatus = eventStatus;
	}
	@Override
	public String toString() {
		return "Event [id=" + id + ", eventName=" + eventName + ", eventOrganizer=" + eventOrganizer + ", eventType="
				+ eventType + ", eventLocation=" + eventLocation + ", ticketPrice=" + ticketPrice + ", eventStatus="
				+ eventStatus + "]";
	}
	
	
	
}
