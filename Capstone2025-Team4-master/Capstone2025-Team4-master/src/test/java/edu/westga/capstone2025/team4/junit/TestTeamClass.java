package edu.westga.capstone2025.team4.junit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.capstone2025.team4.brackets.Team;

class TestTeamClass {

	@Test
	public void testSetTeamName() {
		Team team = new Team();
		team.setTeamName("Destroyers");
		assertEquals("Destroyers", team.getTeamName());
	}
	
	@Test
	public void testSetMemberCount() {
		Team team = new Team();
		team.setMemberCount(3);
		assertEquals(3, team.getMemberCount(), 0.0001);
	}
	
	@Test
	public void testSetRobotCount() {
		Team team = new Team();
		team.setRobotCount(3);
		assertEquals(3, team.getRobotCount(), 0.0001);
	}
	
	@Test
	public void testSetWinCount() {
		Team team = new Team();
		team.setWinCount(3);
		assertEquals(3, team.getWinCount(), 0.0001);
	}
	
	@Test
	public void testSetLossCount() {
		Team team = new Team();
		team.setLossCount(3);
		assertEquals(3, team.getLossCount(), 0.0001);
	}

}
