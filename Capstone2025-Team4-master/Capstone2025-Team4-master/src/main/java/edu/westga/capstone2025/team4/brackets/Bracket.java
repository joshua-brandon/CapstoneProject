package edu.westga.capstone2025.team4.brackets;

import java.util.ArrayList;

public class Bracket {

    private ArrayList<Robot> robots;
    private int roundNumber;
    private int roundTime;
    private int competitorCount;

    public Bracket() {
        // Default constructor
    }

    public Bracket(ArrayList<Robot> robots, int roundNumber, int roundTime, int competitorCount) {

        this.robots = robots;
        this.roundNumber = roundNumber;
        this.roundTime = roundTime;
        this.competitorCount = competitorCount;
    }

    public ArrayList<Robot> getRobots() {
        return robots;


    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public int getRoundTime() {
        return roundTime;
    }

    public int getCompetitorCount() {
        return competitorCount;
    }
}