package com.poliotrack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "field_workers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FieldWorker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "worker_id", unique = true)
    private String workerId;

    @NotBlank
    @Column(name = "full_name")
    private String fullName;

    @NotBlank
    private String phone;

    @NotBlank
    @Column(name = "assigned_area")
    private String assignedArea;

    @NotBlank
    private String district;

    @Enumerated(EnumType.STRING)
    private WorkerStatus status = WorkerStatus.ACTIVE;

    @Column(name = "avatar_initials")
    private String avatarInitials;

    @OneToMany(mappedBy = "assignedWorker", fetch = FetchType.LAZY)
    private List<Child> assignedChildren;

    @OneToMany(mappedBy = "administeredBy", fetch = FetchType.LAZY)
    private List<VaccinationRecord> records;

    public int getChildrenCount() {
        return assignedChildren != null ? assignedChildren.size() : 0;
    }

    public int getVaccinatedCount() {
        if (assignedChildren == null) return 0;
        return (int) assignedChildren.stream()
                .filter(c -> c.getStatus() == Child.VaccinationStatus.VACCINATED)
                .count();
    }

    public enum WorkerStatus {
        ACTIVE, INACTIVE, ON_LEAVE
    }
}
