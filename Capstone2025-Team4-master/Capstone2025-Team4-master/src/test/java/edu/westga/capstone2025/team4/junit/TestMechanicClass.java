package edu.westga.capstone2025.team4.junit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.capstone2025.team4.brackets.Mechanic;

class TestMechanicClass {

	@Test
	public void testValidDriver() {
		Mechanic mechanic = new Mechanic("Frank", "Thomas", 26, "Big Hurt");
		assertEquals("mechanic", mechanic.getTitle());
	}

}
