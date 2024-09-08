package com.dhirunand.springbootwebtutorial.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity // It tells the spring data jpa or hibernate that hey this is the java class that you need to convert to a table inside db
//@Table(name = "employees")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long employeeId;
    private String employeeName;
    private String employeeEmail;
    private int employeeAge;
    private LocalDate dateOfJoining;
    private boolean isActive;

    private String role;


}