package com.coe.enrolment;

import java.util.List;

public class EnrolmentRules {

	public EnrolmentResult check(String courseCode, List<Enrolment> studentEnrolments) {
		return EnrolmentResult.ACCEPTED;
	}
}