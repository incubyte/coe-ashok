package com.coe.enrolment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CourseTest {

	@Test
	void isFullWhenActiveStudentsFillEverySeat() {
		Course course = new Course(30);

		assertTrue(course.isFull(30));
	}
}