package com.cms.CourseManagementSystem.repository;

import com.cms.CourseManagementSystem.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepo extends JpaRepository<Course,Long> {

}
