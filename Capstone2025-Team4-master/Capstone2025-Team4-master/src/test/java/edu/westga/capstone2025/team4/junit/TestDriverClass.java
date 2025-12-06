package edu.westga.capstone2025.team4.junit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.capstone2025.team4.brackets.Driver;

class TestDriverClass {

	@Test
	public void testValidDriver() {
		Driver driver = new Driver("Frank", "Thomas", 26, "Big Hurt");
		assertEquals("driver", driver.getTitle());
	}

}
