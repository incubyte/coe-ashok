package com.coe.enrolment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
class EnrolmentRepositoryTest {

    @Autowired
    private EnrolmentRepository enrolments;

    @Test
    void refusesASecondActiveEnrolmentInTheSameCourse() {
        enrolments.saveAndFlush(new EnrolmentEntity("ravi", "JAVA", EnrolmentStatus.ACTIVE));

        assertThrows(DataIntegrityViolationException.class,
                () -> enrolments.saveAndFlush(new EnrolmentEntity("ravi", "JAVA", EnrolmentStatus.ACTIVE)));
    }

    @Test
    void allowsAStudentToTakeACompletedCourseAgain() {
        enrolments.saveAndFlush(new EnrolmentEntity("ravi", "JAVA", EnrolmentStatus.COMPLETED));
        enrolments.saveAndFlush(new EnrolmentEntity("ravi", "JAVA", EnrolmentStatus.ACTIVE));

        assertEquals(2, enrolments.count());
    }

    @Test
    void countsOnlyActiveStudentsInTheCourse() {
        enrolments.saveAndFlush(new EnrolmentEntity("ravi", "JAVA", EnrolmentStatus.ACTIVE));
        enrolments.saveAndFlush(new EnrolmentEntity("priya", "JAVA", EnrolmentStatus.ACTIVE));
        enrolments.saveAndFlush(new EnrolmentEntity("kumar", "JAVA", EnrolmentStatus.COMPLETED));
        enrolments.saveAndFlush(new EnrolmentEntity("ravi", "ANGULAR", EnrolmentStatus.ACTIVE));

        assertEquals(2, enrolments.countByCourseCodeAndStatus("JAVA", EnrolmentStatus.ACTIVE));
    }
}