package edu.westga.capstone2025.team4.junit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.capstone2025.team4.brackets.Fan;

class TestFanClass {

	@Test
	public void testValidFan() {
		Fan fan = new Fan("Emmett", "Gunton", 16, "Destroyers", 3);
		assertEquals("Destroyers", fan.getFavoriteTeam());
		assertEquals(3, fan.getNumberOfBattlesSeen(), 0.0001);
		assertEquals("fan", fan.getTitle());
	}
	
	@Test
	public void testNullFanFavoriteTeam() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Fan("Emmett", "Gunton", 16, null, 3);
		});
	}
	
	@Test
	public void testNumberOfBattlesSeenZero() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Fan("Emmett", "Gunton", 16, "Cats", 0);
		});
	}

}
