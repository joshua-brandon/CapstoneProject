package edu.westga.capstone2025.team4.brackets;

import java.time.LocalDate;

public class Event {
    public int eventId;
    public String eventName;
    public LocalDate eventDate;
    public String eventLocation;
    public Bracket bracket;

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }
    
    public int getEventId() {
    	return this.eventId;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }
    
    public String getEventName() {
    	return this.eventName;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }
    
    public LocalDate getEventDate() {
    	return this.eventDate;
    }

    public void setEventLocation(String eventLocation) {
        this.eventLocation = eventLocation;
    }
    
    public String getEventLocation() {
    	return this.eventLocation;
    }

    public void setBracket(Bracket bracket) {

        this.bracket = bracket;
    }
    
    public Bracket getEventBracket() {
    	return this.bracket;
    }

}