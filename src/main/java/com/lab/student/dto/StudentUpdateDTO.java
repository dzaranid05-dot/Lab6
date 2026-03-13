package com.lab.student.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentUpdateDTO {

    private String firstName;
    private String lastName;

    @Email
    private String email;

    @Min(16)
    private Integer age;

}
