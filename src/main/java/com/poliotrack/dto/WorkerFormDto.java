package com.poliotrack.dto;

import com.poliotrack.entity.FieldWorker;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkerFormDto {

    private Long id;

    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotBlank(message = "Phone number is required")
    private String phone;

    @NotBlank(message = "Assigned area is required")
    private String assignedArea;

    @NotBlank(message = "District is required")
    private String district;

    @NotNull(message = "Status is required")
    private FieldWorker.WorkerStatus status = FieldWorker.WorkerStatus.ACTIVE;
}
