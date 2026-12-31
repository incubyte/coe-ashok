package com.coe.enrolment;

import java.util.List;

public class EnrolmentRules {

    public EnrolmentResult check(Course course, List<Enrolment> studentEnrolments) {
        for (Enrolment enrolment : studentEnrolments) {
            if (course.code().equals(enrolment.courseCode()) && enrolment.status() == EnrolmentStatus.ACTIVE) {
                return EnrolmentResult.ALREADY_ENROLLED;
            }
        }
        return EnrolmentResult.ACCEPTED;
    }

}