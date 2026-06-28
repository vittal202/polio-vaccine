package com.poliotrack.dto;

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
public class DriveFormDto {

    private Long id;

    @NotBlank(message = "Drive name is required")
    private String driveName;

    @NotNull(message = "Drive date is required")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate driveDate;

    @NotBlank(message = "Location is required")
    private String location;

    @NotBlank(message = "District is required")
    private String district;

    @NotBlank(message = "Village is required")
    private String village;

    private Long assignedWorkerId;

    @NotNull(message = "Target children count is required")
    private Integer targetChildren;

    private Integer vaccinatedCount = 0;

    private String status = "SCHEDULED";
}
