package com.coe.enrolment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CourseTest {

	@Test
	void isFullWhenActiveStudentsFillEverySeat() {
		Course course = new Course(30);

		assertTrue(course.isFull(30));
	}

	@Test
	void isNotFullWhenOneSeatIsLeft() {
		Course course = new Course(30);

		assertFalse(course.isFull(29));
	}

	@Test
	void staysFullWhenActiveStudentsExceedTheSeats() {
		Course course = new Course(30);

		assertTrue(course.isFull(31));
	}
}