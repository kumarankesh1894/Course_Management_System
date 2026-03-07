package com.cms.CourseManagementSystem.dto;


import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponseDTO {

    private Long id;

    private String title;
    private String description;
    private String instructor;
    private Integer duration;
    private Double price;

    private LocalDateTime createdAt;
}
