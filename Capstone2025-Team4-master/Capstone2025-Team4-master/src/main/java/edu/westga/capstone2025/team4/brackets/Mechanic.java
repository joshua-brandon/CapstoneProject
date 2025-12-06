package edu.westga.capstone2025.team4.brackets;

public class Mechanic extends TeamMember {
	private static String title = "mechanic";
	
    public Mechanic(String firstName, String lastName, int age, String codeName) {
    	super(firstName, lastName, age, codeName);
    }
    
    public String getTitle() {
    	return title;
    }
}

