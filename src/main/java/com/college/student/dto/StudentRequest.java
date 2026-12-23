package com.college.student.dto;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class StudentRequest {
    @NotBlank(message = "full name is required")
    private String name;

    @NotNull(message = "enter the age")
    @Min(value = 18, message = "age must be atleast 16")
    @Max(value = 100 , message = "age should be around 100")
    private int age;

    @Email(message = "invalid email format")
    @NotBlank(message = "enter the email")
    private String email;

    @NotBlank(message = "city is missing")
    private String city;

}
