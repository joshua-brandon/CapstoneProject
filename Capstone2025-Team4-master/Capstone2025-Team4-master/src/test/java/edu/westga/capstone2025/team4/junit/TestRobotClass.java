package edu.westga.capstone2025.team4.junit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.capstone2025.team4.brackets.Robot;

class TestRobotClass {

	@Test
	public void testNullRobotName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Robot(3, null, 18);
		});
	}
	
	@Test
	public void testRobotWeightZero() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Robot(0, "Charlie", 18);
		});
	}
	
	@Test
	public void testRobotLengthZero() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Robot(6, "Charlie", 0);
		});
	}
	
	@Test
	public void testValidRobot() {
		Robot robot = new Robot(8, "Charlie", 6);
		assertEquals("Charlie", robot.getName());
		assertEquals(8, robot.getWeight());
		assertEquals(6, robot.getLength());
	}

}
