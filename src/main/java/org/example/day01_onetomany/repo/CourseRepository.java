package org.example.day01_onetomany.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import tasks.Day01_OneToMany_StudentCourse.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
