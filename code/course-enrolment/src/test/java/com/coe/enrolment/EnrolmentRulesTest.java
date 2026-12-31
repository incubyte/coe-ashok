package com.coe.enrolment;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EnrolmentRulesTest {

    private final EnrolmentRules rules = new EnrolmentRules();
	private final Course java = new Course("JAVA", 30, Set.of());
	private final Course angular = new Course("ANGULAR", 30, Set.of());
    private final Course springBoot = new Course("SPRING_BOOT", 30, Set.of("JAVA"));
    @Test
    void rejectsAStudentWhoIsAlreadyActiveInTheCourse() {
        List<Enrolment> enrolments = List.of(new Enrolment("ANGULAR", EnrolmentStatus.ACTIVE));

        assertEquals(EnrolmentResult.ALREADY_ENROLLED, rules.check(angular, enrolments,0));
    }

    @Test
    void acceptsAStudentWhoCompletedTheCourseBefore() {
        List<Enrolment> enrolments = List.of(new Enrolment("JAVA", EnrolmentStatus.COMPLETED));

        assertEquals(EnrolmentResult.ACCEPTED, rules.check(java, enrolments,0));
    }

    @Test
    void acceptsAStudentWhoIsActiveInADifferentCourse() {
        List<Enrolment> enrolments = List.of(new Enrolment("JAVA", EnrolmentStatus.ACTIVE));

        assertEquals(EnrolmentResult.ACCEPTED, rules.check(angular, enrolments,0));
    }

    @Test
    void rejectsAStudentWhoIsStillStudyingThePrerequisite() {
        List<Enrolment> enrolments = List.of(new Enrolment("JAVA", EnrolmentStatus.ACTIVE));

        assertEquals(EnrolmentResult.PREREQUISITE_MISSING, rules.check(springBoot, enrolments,0));
    }

    @Test
    void acceptsAStudentWhoCompletedThePrerequisite() {
        List<Enrolment> enrolments = List.of(new Enrolment("JAVA", EnrolmentStatus.COMPLETED));

        assertEquals(EnrolmentResult.ACCEPTED, rules.check(springBoot, enrolments,0));
    }

    @Test
    void rejectsAStudentWhoNeverTookThePrerequisite() {
        assertEquals(EnrolmentResult.PREREQUISITE_MISSING, rules.check(springBoot, List.of(),0));
    }

    @Test
    void rejectsAStudentWhoCompletedOnlyOneOfTwoPrerequisites() {
        Course dataAccess = new Course("DATA_ACCESS", 30, Set.of("JAVA", "DATABASE"));
        List<Enrolment> enrolments = List.of(new Enrolment("JAVA", EnrolmentStatus.COMPLETED));
        assertEquals(EnrolmentResult.PREREQUISITE_MISSING, rules.check(dataAccess, enrolments,0));
    }
    @Test
    void acceptsAStudentWhoCompletedBothPrerequisites() {
        Course dataAccess = new Course("DATA_ACCESS", 30, Set.of("JAVA", "DATABASE"));
        List<Enrolment> enrolments = List.of(
                new Enrolment("JAVA", EnrolmentStatus.COMPLETED),
                new Enrolment("DATABASE", EnrolmentStatus.COMPLETED));

        assertEquals(EnrolmentResult.ACCEPTED, rules.check(dataAccess, enrolments,0));
    }
    @Test
    void rejectsAStudentWhenTheCourseIsFull() {
        assertEquals(EnrolmentResult.COURSE_FULL, rules.check(java, List.of(), 30));
    }

    @Test
    void tellsAnActiveStudentTheyAreEnrolledEvenWhenTheCourseIsFull() {
        List<Enrolment> enrolments = List.of(new Enrolment("JAVA", EnrolmentStatus.ACTIVE));

        assertEquals(EnrolmentResult.ALREADY_ENROLLED, rules.check(java, enrolments, 30));
    }

    @Test
    void reportsAMissingPrerequisiteEvenWhenTheCourseIsFull() {
        assertEquals(EnrolmentResult.PREREQUISITE_MISSING, rules.check(springBoot, List.of(), 30));
    }

    @Test
    void tellsAnActiveStudentTheyAreEnrolledEvenWhenAPrerequisiteIsMissing() {
        List<Enrolment> enrolments = List.of(new Enrolment("SPRING_BOOT", EnrolmentStatus.ACTIVE));

        assertEquals(EnrolmentResult.ALREADY_ENROLLED, rules.check(springBoot, enrolments, 0));
    }

    @Test
    void rejectsAStudentWhoIsAlreadyRetakingTheCourse() {
        List<Enrolment> enrolments = List.of(
                new Enrolment("JAVA", EnrolmentStatus.COMPLETED),
                new Enrolment("JAVA", EnrolmentStatus.ACTIVE));

        assertEquals(EnrolmentResult.ALREADY_ENROLLED, rules.check(java, enrolments, 1));
    }

    @Test
    void acceptsAStudentWhoIsRetakingACompletedPrerequisite() {
        List<Enrolment> enrolments = List.of(
                new Enrolment("JAVA", EnrolmentStatus.COMPLETED),
                new Enrolment("JAVA", EnrolmentStatus.ACTIVE));

        assertEquals(EnrolmentResult.ACCEPTED, rules.check(springBoot, enrolments, 0));
    }
}