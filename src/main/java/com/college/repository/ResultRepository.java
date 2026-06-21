package com.college.repository;

import com.college.model.Result;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Long> {
    @EntityGraph(attributePaths = "student")
    List<Result> findAllByOrderByIdDesc();

    @EntityGraph(attributePaths = "student")
    List<Result> findByStudentIdAndCourseIgnoreCaseOrderByIdDesc(Long studentId, String course);

    @EntityGraph(attributePaths = "student")
    List<Result> findByStudentIdAndCourseIgnoreCaseAndStudent_DobOrderByIdDesc(Long studentId, String course, LocalDate dob);
}
