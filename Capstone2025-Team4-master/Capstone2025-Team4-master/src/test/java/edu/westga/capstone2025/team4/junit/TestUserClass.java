package edu.westga.capstone2025.team4.junit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import edu.westga.capstone2025.team4.brackets.User;

class TestUserClass {

	@Test
	public void testValidUser() {
		User user = new User("Ellis", "Gunton", 18);
		assertEquals("Ellis Gunton", user.getFullName());
		assertEquals(18, user.getAge(), 0.0001);
	}
	
	@Test
	public void testSetFirstAndLastName() {
		User user = new User("Ellis", "Gunton", 18);
		user.setFirstName("Flappy");
		user.setLastName("Bird");
		assertEquals("Flappy Bird", user.getFullName());
	}
	
	@Test
	public void testSetAge() {
		User user = new User("Ellis", "Gunton", 18);
		user.setAge(12);
		assertEquals(12, user.getAge(), 0.0001);
	}

}
