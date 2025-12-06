package edu.westga.capstone2025.team4.brackets;

public class Organizer extends User {
    private int eventsHosted;
    private static String title = "organizer";

    public Organizer(String firstName, String lastName, int age, int eventsHosted) {
        super(firstName, lastName, age);
        if(eventsHosted <= 0) {
        	throw new IllegalArgumentException("eventsHosted must be greater than 0");
        }
        this.eventsHosted = eventsHosted;
    }
    
    public int getEventsHosted() {
    	return this.eventsHosted;
    }
    
    public void setEventsHosted(int eventsHosted) {
    	if(eventsHosted <= 0) {
        	throw new IllegalArgumentException("eventsHosted must be greater than 0");
        }
    	this.eventsHosted = eventsHosted;
    }
    
    public String getTitle() {
    	return title;
    }
}

