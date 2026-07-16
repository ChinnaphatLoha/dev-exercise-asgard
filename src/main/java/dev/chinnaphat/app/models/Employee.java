package dev.chinnaphat.app.models;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    private Integer id;

    private String firstName;

    private String lastName;

    private String email;

    private String department;

    private String jobTitle;

    private Integer salary;

    private LocalDate hireDate;

    private String employmentType;

    private Boolean isActive;

}
