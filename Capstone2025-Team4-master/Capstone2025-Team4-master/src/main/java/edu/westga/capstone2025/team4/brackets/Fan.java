package edu.westga.capstone2025.team4.brackets;

public class Fan extends User {
    private String favoriteTeam;
    private int numberOfBattlesSeen;
    private static String title = "fan";
    
    public Fan(String firstName, String lastName, int age, String favoriteTeam, int numberOfBattlesSeen) {
        super(firstName, lastName, age);
        if(numberOfBattlesSeen <= 0) {
        	throw new IllegalArgumentException("eventsHosted must be greater than 0");
        }
        if(favoriteTeam == null || favoriteTeam.isEmpty()) {
    		throw new IllegalArgumentException("favoriteTeam cannot be null or empty");
    	}
        this.favoriteTeam = favoriteTeam;
        this.numberOfBattlesSeen = numberOfBattlesSeen;
    }
    
    public String getFavoriteTeam() {
    	return this.favoriteTeam;
    }
    public int getNumberOfBattlesSeen() {
    	return this.numberOfBattlesSeen;
    }
    public void setFavoriteTeam(String favoriteTeam) {
    	if(favoriteTeam == null || favoriteTeam.isEmpty()) {
    		throw new IllegalArgumentException("favoriteTeam cannot be null or empty");
    	}
    	this.favoriteTeam = favoriteTeam;
    }
    public void setNumberOfBattlesSeen(int numberOfBattlesSeen) {
    	if(numberOfBattlesSeen <= 0) {
        	throw new IllegalArgumentException("eventsHosted must be greater than 0");
        }
    	this.numberOfBattlesSeen = numberOfBattlesSeen;
    }
    
    public String getTitle() {
    	return title;
    }
}

