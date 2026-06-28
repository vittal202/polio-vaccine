package com.poliotrack.service;

import com.poliotrack.dto.DriveFormDto;
import com.poliotrack.entity.FieldWorker;
import com.poliotrack.entity.VaccinationDrive;
import com.poliotrack.entity.VaccinationRecord;
import com.poliotrack.repository.FieldWorkerRepository;
import com.poliotrack.repository.VaccinationDriveRepository;
import com.poliotrack.repository.VaccinationRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VaccinationService {

    private final FieldWorkerRepository fieldWorkerRepository;

    private final VaccinationDriveRepository driveRepository;
    private final VaccinationRecordRepository recordRepository;

    public List<VaccinationDrive> getUpcomingDrives() {
        return driveRepository.findByDriveDateGreaterThanEqualOrderByDriveDateAsc(LocalDate.now());
    }

    public List<VaccinationRecord> getAllRecords() {
        return recordRepository.findAllWithDetails();
    }

    public List<VaccinationRecord> getRecordsByChild(Long childId) {
        return recordRepository.findByChildIdOrdered(childId);
    }

    public Optional<VaccinationDrive> findDriveById(Long id) {
        return driveRepository.findById(id);
    }

    @Transactional
    public VaccinationDrive saveDrive(DriveFormDto dto) {
        VaccinationDrive drive;
        if (dto.getId() != null) {
            drive = driveRepository.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("Drive not found: " + dto.getId()));
        } else {
            drive = new VaccinationDrive();
        }

        drive.setDriveName(dto.getDriveName());
        drive.setDriveDate(dto.getDriveDate());
        drive.setLocation(dto.getLocation());
        drive.setDistrict(dto.getDistrict());
        drive.setVillage(dto.getVillage());
        drive.setTargetChildren(dto.getTargetChildren());
        drive.setVaccinatedCount(dto.getVaccinatedCount() != null ? dto.getVaccinatedCount() : 0);
        drive.setStatus(VaccinationDrive.DriveStatus.valueOf(dto.getStatus()));

        if (dto.getAssignedWorkerId() != null) {
            fieldWorkerRepository.findById(dto.getAssignedWorkerId())
                    .ifPresent(drive::setAssignedWorker);
        }

        return driveRepository.save(drive);
    }

    @Transactional
    public void deleteDrive(Long id) {
        driveRepository.deleteById(id);
    }

    public DriveFormDto toDriveDto(VaccinationDrive drive) {
        DriveFormDto dto = new DriveFormDto();
        dto.setId(drive.getId());
        dto.setDriveName(drive.getDriveName());
        dto.setDriveDate(drive.getDriveDate());
        dto.setLocation(drive.getLocation());
        dto.setDistrict(drive.getDistrict());
        dto.setVillage(drive.getVillage());
        dto.setTargetChildren(drive.getTargetChildren());
        dto.setVaccinatedCount(drive.getVaccinatedCount());
        dto.setStatus(drive.getStatus() != null ? drive.getStatus().name() : "SCHEDULED");
        if (drive.getAssignedWorker() != null) {
            dto.setAssignedWorkerId(drive.getAssignedWorker().getId());
        }
        return dto;
    }
}
