package edu.westga.capstone2025.team4.brackets;

/**
 * Represents a team in the competition.
 * A team has attributes such as team name, member count, robot count, win count, and loss count.
 */
public class Team {
    private String teamName;
    private int memberCount;
    private int robotCount;
    private int winCount;
    private int lossCount;

    /**
     * Gets the name of the team.
     *
     * @return the team name
     */
    public String getTeamName() {
        return teamName;
    }

    /**
     * Sets the name of the team.
     *
     * @param teamName the new team name
     */
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    /**
     * Gets the number of members in the team.
     *
     * @return the member count
     */
    public int getMemberCount() {
        return memberCount;
    }

    /**
     * Sets the number of members in the team.
     *
     * @param memberCount the new member count
     */
    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }

    /**
     * Gets the number of robots in the team.
     *
     * @return the robot count
     */

    public int getRobotCount() {
        return robotCount;
    }

    /**
     * Sets the number of robots in the team.
     *
     * @param robotCount the new robot count
     */
    public void setRobotCount(int robotCount) {
        this.robotCount = robotCount;
    }

    /**
     * Gets the number of wins the team has.
     *
     * @return the win count
     */

    public int getWinCount() {
        return winCount;
    }

    /**
     * Sets the number of wins the team has.
     *
     * @param winCount the new win count
     */
    public void setWinCount(int winCount) {
        this.winCount = winCount;
    }

    /**
     * Gets the number of losses the team has.
     *
     * @return the loss count
     */

    public int getLossCount() {
        return lossCount;
    }

    /**
     * Sets the number of losses the team has.
     *
     * @param lossCount the new loss count
     */
    public void setLossCount(int lossCount) {
        this.lossCount = lossCount;
    }
}