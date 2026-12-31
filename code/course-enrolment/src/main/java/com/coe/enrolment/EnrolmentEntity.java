package com.coe.enrolment;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "enrolments")
public class EnrolmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentId;
    private String courseCode;

    @Enumerated(EnumType.STRING)
    private EnrolmentStatus status;

    protected EnrolmentEntity() {
    }

    public EnrolmentEntity(String studentId, String courseCode, EnrolmentStatus status) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.status = status;
    }
}