package com.pm.patientservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PatientRequestDTO {
    @NotBlank (message = "Name is required" )
    @Size (max = 100, message = "Name must not exceed 100 characters")
    private String name;

    @NotBlank (message = "Email is required" )
    @Email (message = "Invalid email address")
    private String email;

    @NotBlank (message = "Address is required" )
    private String adress;

    @NotBlank (message = "Date of birth is required" )
    private String dateOfBirth;

    @NotNull (message = "Registration date is required" )
    private String registrationDate;
    
}
