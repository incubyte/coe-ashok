package com.coe.enrolment;

import java.util.Set;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CourseTest {

	private final Course java = new Course("JAVA", 30, Set.of());

	@Test
	void isFullWhenActiveStudentsFillEverySeat() {
		assertTrue(java.isFull(30));
	}

	@Test
	void isNotFullWhenOneSeatIsLeft() {
		assertFalse(java.isFull(29));
	}

	@Test
	void staysFullWhenActiveStudentsExceedTheSeats() {
		assertTrue(java.isFull(31));
	}
}