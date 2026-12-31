package com.coe.enrolment;

import java.util.Set;

public class Course {

	private final String code;
	private final int seats;
	private final Set<String> prerequisites;

	public Course(String code, int seats, Set<String> prerequisites) {
		this.code = code;
		this.seats = seats;
		this.prerequisites = prerequisites;
	}

	public String code() {
		return code;
	}

	public Set<String> prerequisites() {
		return prerequisites;
	}

	public boolean isFull(int activeStudents) {
		return activeStudents >= seats;
	}
}