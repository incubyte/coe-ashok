package com.coe.enrolment;

import java.util.List;

public class EnrolmentRules {

    public EnrolmentResult check(Course course, List<Enrolment> studentEnrolments, int activeStudents) {
        if (hasEnrolment(course.code(), EnrolmentStatus.ACTIVE, studentEnrolments)) {
            return EnrolmentResult.ALREADY_ENROLLED;
        }
        for (String prerequisite : course.prerequisites()) {
            if (!hasEnrolment(prerequisite, EnrolmentStatus.COMPLETED, studentEnrolments)) {
                return EnrolmentResult.PREREQUISITE_MISSING;
            }
        }
        if (course.isFull(activeStudents)) {
            return EnrolmentResult.COURSE_FULL;
        }
        return EnrolmentResult.ACCEPTED;
    }

    private boolean hasEnrolment(String courseCode, EnrolmentStatus status, List<Enrolment> studentEnrolments) {
        for (Enrolment enrolment : studentEnrolments) {
            if (courseCode.equals(enrolment.courseCode()) && enrolment.status() == status) {
                return true;
            }
        }
        return false;
    }
}