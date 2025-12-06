package edu.westga.capstone2025.team4.brackets;

public class Driver extends TeamMember {
  private static String title = "driver";
  
    public Driver(String firstName, String lastName, int age, String codeName) {
        super(firstName, lastName, age, codeName);
    }
  public String getTitle() {
    	return title;
    }
}

