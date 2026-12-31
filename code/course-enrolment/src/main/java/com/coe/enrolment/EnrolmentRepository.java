package com.coe.enrolment;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrolmentRepository extends JpaRepository<EnrolmentEntity, Long> {

    long countByCourseCodeAndStatus(String courseCode, EnrolmentStatus status);
}