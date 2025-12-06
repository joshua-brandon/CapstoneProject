package edu.westga.capstone2025.team4.junit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.capstone2025.team4.brackets.TeamMember;

class TestTeamMemberClass {

	@Test
	public void testvalidTeamMember() {
		TeamMember teamMember = new TeamMember("Frank", "Thomas", 26,  "Big Hurt");
		assertEquals("Big Hurt", teamMember.getCodeName());
	}
	
	@Test
	public void testSetCodeName() {
		TeamMember teamMember = new TeamMember("Frank", "Thomas", 26,  "Big Hurt");
		teamMember.setCodeName("Fluffy");
		assertEquals("Fluffy", teamMember.getCodeName());
	}

}
