package com.coe.enrolment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import static org.junit.jupiter.api.Assertions.assertThrows;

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
}