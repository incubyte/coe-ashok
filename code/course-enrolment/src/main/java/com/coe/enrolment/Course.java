package com.coe.enrolment;

public class Course {

	private final int seats;

	public Course(int seats) {
		this.seats = seats;
	}

	public boolean isFull(int activeStudents) {
		return activeStudents >= seats;
	}
}