package edu.westga.capstone2025.team4.brackets;

public class Manager extends TeamMember {
	private static String title = "manager";
	
    public Manager(String firstName, String lastName, int age, String codeName) {
    	super(firstName, lastName, age, codeName);
    }
    
    public String getTitle() {
    	return title;
    }
}

