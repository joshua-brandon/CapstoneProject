package edu.westga.capstone2025.team4.junit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.capstone2025.team4.brackets.Organizer;

class TestOrganizerClass {

	@Test
	public void testValidOrganizer() {
		Organizer organizer = new Organizer("Bonnie", "Hunt", 42, 2);
		assertEquals(2, organizer.getEventsHosted(), 0.0001);
		assertEquals("organizer", organizer.getTitle());
	}
	
	@Test
	public void testNumberOfEventsHostedZero() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Organizer("Bonnie", "Hunt", 42, 0);
		});
	}
	
	@Test
	public void testSetEventsHosted() {
		Organizer organizer = new Organizer("Bonnie", "Hunt", 42, 2);
		organizer.setEventsHosted(5);
		assertEquals(5, organizer.getEventsHosted(), 0.0001);
	}

}
