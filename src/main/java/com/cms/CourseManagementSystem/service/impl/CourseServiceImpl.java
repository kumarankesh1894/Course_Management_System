package com.cms.CourseManagementSystem.service.impl;

import com.cms.CourseManagementSystem.dto.CourseRequestDTO;
import com.cms.CourseManagementSystem.dto.CourseResponseDTO;
import com.cms.CourseManagementSystem.entity.Course;
import com.cms.CourseManagementSystem.exception.ResourceNotFoundException;
import com.cms.CourseManagementSystem.repository.CourseRepo;
import com.cms.CourseManagementSystem.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepo courseRepo;
    private final ModelMapper modelMapper;
    @Override
    public CourseResponseDTO save(CourseRequestDTO courseRequestDTO) {
        Course course = modelMapper.map(courseRequestDTO, Course.class);
       Course saveCourse= courseRepo.save(course);
        CourseResponseDTO courseResponseDTO = modelMapper.map(saveCourse,CourseResponseDTO.class);
        return courseResponseDTO;
    }

    @Override
    public CourseResponseDTO getCourseById(Long id) {
        Course course = courseRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Course Does not exist"));
        return modelMapper.map(course,CourseResponseDTO.class);
    }

    @Override
    public Page<CourseResponseDTO> getAllCourses(int pageNo, int pageSize, String sortBy) {
        Pageable pageable = PageRequest.of(pageNo,pageSize, Sort.by(sortBy));
        Page<Course> coursePage = courseRepo.findAll(pageable);

        return coursePage.map(course->modelMapper.map(course,CourseResponseDTO.class));
    }

    @Override
    public CourseResponseDTO updateCourseById(Long id,CourseRequestDTO courseRequestDTO) {
       Course course = courseRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Course does not exist"));
        modelMapper.map(courseRequestDTO,course);
        Course updateCourse = courseRepo.save(course);
        return modelMapper.map(updateCourse, CourseResponseDTO.class);
    }

    public void deleteCourseById(Long id){
        Course course  = courseRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Course does not exist"));
        courseRepo.delete(course);
    }
}
