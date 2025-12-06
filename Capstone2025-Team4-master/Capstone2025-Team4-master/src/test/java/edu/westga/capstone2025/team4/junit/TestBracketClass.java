package edu.westga.capstone2025.team4.junit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.capstone2025.team4.brackets.Bracket;

class TestBracketClass {

	@Test
	public void testDefaultConstructor() {
		Bracket bracket = new Bracket();
		assertEquals(0, bracket.getRoundNumber(), 0.0001);
		assertEquals(0, bracket.getRoundTime(), 0.0001);
		assertEquals(0, bracket.getCompetitorCount(), 0.0001);
	}
	
	@Test
	public void testBracketConstructor() {
		Bracket bracket = new Bracket(null, 1, 90, 8);
		assertEquals(1, bracket.getRoundNumber(), 0.0001);
		assertEquals(90, bracket.getRoundTime(), 0.0001);
		assertEquals(8, bracket.getCompetitorCount(), 0.0001);
	}

}
