package com.coe.enrolment;

import java.util.List;

public class EnrolmentRules {

    public EnrolmentResult check(Course course, List<Enrolment> studentEnrolments) {
        for (Enrolment enrolment : studentEnrolments) {
            if (course.code().equals(enrolment.courseCode()) && enrolment.status() == EnrolmentStatus.ACTIVE) {
                return EnrolmentResult.ALREADY_ENROLLED;
            }
        }
        for (String prerequisite : course.prerequisites()) {
            if (!hasCompleted(prerequisite, studentEnrolments)) {
                return EnrolmentResult.PREREQUISITE_MISSING;
            }
        }
        return EnrolmentResult.ACCEPTED;
    }

    private boolean hasCompleted(String courseCode, List<Enrolment> studentEnrolments) {
        for (Enrolment enrolment : studentEnrolments) {
            if (courseCode.equals(enrolment.courseCode()) && enrolment.status() == EnrolmentStatus.COMPLETED) {
                return true;
            }
        }
        return false;
    }

}