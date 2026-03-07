package com.cms.CourseManagementSystem.controller;


import com.cms.CourseManagementSystem.dto.CourseRequestDTO;
import com.cms.CourseManagementSystem.dto.CourseResponseDTO;
import com.cms.CourseManagementSystem.payload.ApiResponse;
import com.cms.CourseManagementSystem.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/course")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @PostMapping("/saveCourse")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> saveCourse(@Valid @RequestBody CourseRequestDTO courseRequestDTO){
        CourseResponseDTO courseResponseDTO = courseService.save(courseRequestDTO);
        return new ResponseEntity<>(new ApiResponse<>(true,"Course Created Successfully",courseResponseDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> getCourseById(@PathVariable Long id){
        CourseResponseDTO courseResponseDTO = courseService.getCourseById(id);
        return new ResponseEntity<>(new ApiResponse<>(true,"Course Data Fetched Successfully",courseResponseDTO), HttpStatus.FOUND);
    }
    @GetMapping("/courses")
    public ResponseEntity<ApiResponse<Page<CourseResponseDTO>>> getAllCourse(@RequestParam(defaultValue = "0") int pageNo, @RequestParam(defaultValue = "10") int pageSize,@RequestParam(defaultValue = "id") String sortBy){
        Page<CourseResponseDTO> pageCourses = courseService.getAllCourses(pageNo,pageSize,sortBy);
        return new ResponseEntity<>(new ApiResponse<>(true,"Courses fetched successfully",pageCourses),HttpStatus.OK);
    }

    @PutMapping("/updateCourse/{id}")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> updateCourseById(@PathVariable Long id,@Valid @RequestBody CourseRequestDTO courseRequestDTO){
        CourseResponseDTO courseResponseDTO = courseService.updateCourseById(id,courseRequestDTO);
        return new ResponseEntity<>(new ApiResponse<>(true,"Course Data Updated Successfully",courseResponseDTO), HttpStatus.OK);

    }

    @DeleteMapping("/deleteCourse/{id}")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> deleteCourseById(@PathVariable Long id){
        courseService.deleteCourseById(id);
        return new ResponseEntity<>(new ApiResponse<>(true,"Course Data Deleted Successfully",null), HttpStatus.OK);
    }

}
