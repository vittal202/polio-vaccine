package com.poliotrack.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "vaccination_drives")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VaccinationDrive {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "drive_name")
    private String driveName;

    @Column(name = "drive_date")
    private LocalDate driveDate;

    private String location;
    private String district;
    private String village;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_worker_id")
    private FieldWorker assignedWorker;

    @Column(name = "target_children")
    private Integer targetChildren;

    @Column(name = "vaccinated_count")
    private Integer vaccinatedCount = 0;

    @Enumerated(EnumType.STRING)
    private DriveStatus status = DriveStatus.SCHEDULED;

    public enum DriveStatus {
        SCHEDULED, COMPLETED, CANCELLED, IN_PROGRESS
    }
}
