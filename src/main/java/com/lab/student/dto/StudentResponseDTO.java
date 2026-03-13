package com.lab.student.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class StudentResponseDTO {

        private Long id;
        private String firstName;
        private String lastName;
        private String email;
        private Integer age;
        private LocalDateTime createdAt;

    }