package com.poliotrack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "children")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Child {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "child_id", unique = true)
    private String childId;

    @NotBlank
    @Column(name = "full_name")
    private String fullName;

    @NotNull
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @NotBlank
    @Column(name = "parent_name")
    private String parentName;

    @Column(name = "parent_phone")
    private String parentPhone;

    @NotBlank
    private String village;

    @NotBlank
    private String district;

    @NotBlank
    private String state;

    @Column(name = "doses_received")
    private Integer dosesReceived = 0;

    @Column(name = "last_vaccine_date")
    private LocalDate lastVaccineDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "field_worker_id")
    private FieldWorker assignedWorker;

    @Column(length = 1000)
    private String notes;

    @Enumerated(EnumType.STRING)
    private VaccinationStatus status = VaccinationStatus.PENDING;

    @OneToMany(mappedBy = "child", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<VaccinationRecord> vaccinationRecords;

    @Column(name = "created_date")
    private LocalDate createdDate = LocalDate.now();

    public int getAgeInMonths() {
        if (dateOfBirth == null) return 0;
        LocalDate now = LocalDate.now();
        int months = (now.getYear() - dateOfBirth.getYear()) * 12
                + (now.getMonthValue() - dateOfBirth.getMonthValue());
        return Math.max(0, months);
    }

    public String getAgeDisplay() {
        int months = getAgeInMonths();
        if (months < 12) return months + "m";
        int years = months / 12;
        int rem = months % 12;
        return rem > 0 ? years + "y " + rem + "m" : years + "y";
    }

    public enum Gender {
        MALE, FEMALE, OTHER
    }

    public enum VaccinationStatus {
        VACCINATED, PENDING, MISSED, EXEMPT
    }
}
