package com.dhirunand.springbootwebtutorial.dto;

import com.dhirunand.springbootwebtutorial.annotations.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

//Data Transfer Object, used to transfer data from client to controller & then to a service, i.e dto stays to presentation layer they don't go to service layer
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
    // This is basically a POJO class (plain old Java object), used to define some n=entities in our code

    private Long employeeId;

    @NotBlank(message = "Name of employee cannot be blank")
    @Size(min = 3, max = 10, message = "Number of characters in the name should be in range: [3, 10]")
    private String employeeName;

    @NotBlank(message = "Email of employee cannot be blank")
    @Email(message = "Email should be a valid email")
    private String employeeEmail;

    @NotNull(message = "Age of employee cannot be blank")
    @Max(value = 80, message = "Age cannot be greater than 80")
    @Min(value = 18, message = "Age cannot be lesser than 18")
    private int employeeAge;

    @NotBlank(message = "Role of employee cannot be blank")
//    @Pattern(regexp = "^(ADMIN|USER)$", message = "The role of employee can be ADMIN or USER")
    @EmployeeRoleValidation
    private String role; // ADMIN, USER

    @NotNull(message = "Salary of employee should not be null")
    @Positive(message = "The salary of employee should be positive")
    @Digits(integer = 6, fraction = 2, message = "The salary can be in the form: XXXXX.YY")
    private double salary;

    @PastOrPresent(message = "Date of joining cannot be future")
    private LocalDate dateOfJoining;

    @AssertTrue(message = "Employee should be active")
    @JsonProperty("isActive")
    private boolean isActive;

}
