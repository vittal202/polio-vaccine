package com.poliotrack.repository;

import com.poliotrack.entity.VaccinationDrive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VaccinationDriveRepository extends JpaRepository<VaccinationDrive, Long> {
    List<VaccinationDrive> findByDriveDateGreaterThanEqualOrderByDriveDateAsc(LocalDate date);
    List<VaccinationDrive> findByStatus(VaccinationDrive.DriveStatus status);
    List<VaccinationDrive> findByDriveDateBetween(LocalDate start, LocalDate end);
}
