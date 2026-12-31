package com.coe.enrolment;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EnrolmentRulesTest {

	private final EnrolmentRules rules = new EnrolmentRules();

	@Test
	void rejectsAStudentWhoIsAlreadyActiveInTheCourse() {
		List<Enrolment> enrolments = List.of(new Enrolment("ANGULAR", EnrolmentStatus.ACTIVE));

		assertEquals(EnrolmentResult.ALREADY_ENROLLED, rules.check("ANGULAR", enrolments));
	}
}