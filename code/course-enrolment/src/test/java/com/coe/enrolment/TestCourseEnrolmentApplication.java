package com.coe.enrolment;

import org.springframework.boot.SpringApplication;

public class TestCourseEnrolmentApplication {

	public static void main(String[] args) {
		SpringApplication.from(CourseEnrolmentApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
