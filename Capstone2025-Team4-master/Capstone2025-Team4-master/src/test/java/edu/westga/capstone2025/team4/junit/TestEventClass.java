package edu.westga.capstone2025.team4.junit;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import edu.westga.capstone2025.team4.brackets.Bracket;
import edu.westga.capstone2025.team4.brackets.Event;

class TestEventClass {

	@Test
	public void testSetEventId() {
		Event event = new Event();
		event.setEventId(1);
		assertEquals(1, event.getEventId(), 0.0001);
	}
	
	@Test
	public void testSetEventName() {
		Event event = new Event();
		event.setEventName("Smashdown");
		assertEquals("Smashdown", event.getEventName());
	}
	
	@Test
	public void testSetEventLocation() {
		Event event = new Event();
		event.setEventLocation("Smashdown");
		assertEquals("Smashdown", event.getEventLocation());
	}
	
	@Test
	public void testSetEventDate() {
		Event event = new Event();
		event.setEventDate(LocalDate.parse("2024-07-24"));
		assertEquals(LocalDate.parse("2024-07-24"), event.getEventDate());
	}
	
	@Test
	public void testSetBracket() {
		Event event = new Event();
		Bracket bracket = new Bracket();
		event.setBracket(bracket);
		assertEquals(bracket, event.getEventBracket());
	}

}
