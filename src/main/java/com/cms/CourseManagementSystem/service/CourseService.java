package com.cms.CourseManagementSystem.service;

import com.cms.CourseManagementSystem.dto.CourseRequestDTO;
import com.cms.CourseManagementSystem.dto.CourseResponseDTO;
import org.springframework.data.domain.Page;

public interface CourseService {
    CourseResponseDTO save(CourseRequestDTO courseRequestDTO);

    CourseResponseDTO getCourseById(Long id);
    Page<CourseResponseDTO> getAllCourses(int page, int size, String sortBy);
    CourseResponseDTO updateCourseById(Long id, CourseRequestDTO courseRequestDTO);

    void deleteCourseById(Long id);
}
