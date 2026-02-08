package com.nawar.rest_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddStudentRequestDto {

    @NotBlank(message = "Name is Required")
    @Size(min = 3, max = 30, message = "Name Length must be between 3 To 30")
    private String name;

    @Email
    @NotBlank(message = "Email is Required")
    private String email;
}
