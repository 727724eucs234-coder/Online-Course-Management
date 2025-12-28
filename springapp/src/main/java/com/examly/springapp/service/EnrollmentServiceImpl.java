package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Enrollment;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    @Override
    public Enrollment addEnrollment(Enrollment enrollment) {
        return enrollment;
    }

    @Override
    public List<Enrollment> getAllEnrollments() {
        return List.of();
    }
}
