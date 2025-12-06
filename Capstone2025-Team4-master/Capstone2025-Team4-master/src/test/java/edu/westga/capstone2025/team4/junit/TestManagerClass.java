package edu.westga.capstone2025.team4.junit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.capstone2025.team4.brackets.Manager;

class TestManagerClass {

	@Test
	public void testValidDriver() {
		Manager manager = new Manager("Frank", "Thomas", 26, "Big Hurt");
		assertEquals("manager", manager.getTitle());
	}

}
