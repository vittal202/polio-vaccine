package com.poliotrack.dto;

import com.poliotrack.entity.Child;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChildFormDto {

    private Long id;

    @NotBlank(message = "Child name is required")
    private String fullName;

    @NotNull(message = "Date of birth is required")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateOfBirth;

    @NotNull(message = "Gender is required")
    private Child.Gender gender;

    @NotBlank(message = "Parent name is required")
    private String parentName;

    private String parentPhone;

    @NotBlank(message = "Village is required")
    private String village;

    @NotBlank(message = "District is required")
    private String district;

    @NotBlank(message = "State is required")
    private String state;

    private Integer dosesReceived = 0;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate lastVaccineDate;

    private Long assignedWorkerId;

    private String notes;

    private Child.VaccinationStatus status = Child.VaccinationStatus.PENDING;
}
