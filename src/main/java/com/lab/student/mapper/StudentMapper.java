package com.lab.student.mapper;

import com.lab.student.dto.StudentCreateDTO;
import com.lab.student.dto.StudentResponseDTO;
import com.lab.student.dto.StudentUpdateDTO;
import com.lab.student.entity.Student;

import java.time.LocalDateTime;

public class StudentMapper {


    public static Student toEntity(StudentCreateDTO dto) {
        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());
        student.setCreatedAt(LocalDateTime.now());
        return student;
    }

    public static StudentResponseDTO toResponseDTO(Student student) {
        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());
        dto.setCreatedAt(student.getCreatedAt());
        return dto;
    }

    public static void updateEntity(Student student, StudentUpdateDTO dto) {
        if (dto.getFirstName() != null) {
            student.setFirstName(dto.getFirstName());
        }
        if (dto.getLastName() != null) {
            student.setLastName(dto.getLastName());
        }
        if (dto.getEmail() != null) {
            student.setEmail(dto.getEmail());
        }
        if (dto.getAge() != null) {
            student.setAge(dto.getAge());
        }
    }
}
