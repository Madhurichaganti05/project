package com.example1.project.Repository;





import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example1.project.Model.Course;


@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}

