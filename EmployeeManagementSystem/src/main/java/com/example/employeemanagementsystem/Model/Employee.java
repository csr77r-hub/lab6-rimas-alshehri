package com.example.employeemanagementsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Employee {
    @NotEmpty(message = "id should be not empty")
    @Size(min = 2, message = "Size should be more than 2 characters")
    private String id;

    @NotEmpty(message = "name should be not empty")
    @Size(min = 4, message = "Size should be more than 4 characters")
    @Pattern(regexp = "[A-Za-z]+", message = "name should be contain character only")
    private String name;

    @Email(message = "email should be contain @")
    private String email;

    @Pattern(regexp = "05[0-9]{8}", message = "phoneNumber should be start with 05")
    private String phoneNumber;

    @NotNull(message = "age should be not empty")
    @Positive(message = "age should be positive number")
    @Min(value = 25, message = "Size should be more than 25")
    private int age;

    @NotEmpty(message = "position should be not empty")
    @Pattern(regexp = "supervisor|coordinator", message = "Position should be supervisor or coordinator.")
    private String position;

    private boolean onLeave = false;

    @NotNull(message = "hireDate should be not empty")
    @PastOrPresent(message = "Date should be the present or past")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate hireDate;

    @NotNull(message = "annualLeave should be not empty")
    @Positive(message = "annualLeave should be positive number")
    private int annualLeave;

}
