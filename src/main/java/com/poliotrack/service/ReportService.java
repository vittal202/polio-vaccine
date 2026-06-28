package com.poliotrack.service;

import com.opencsv.CSVWriter;
import com.poliotrack.dto.VillageStatsDto;
import com.poliotrack.dto.WorkerFormDto;
import com.poliotrack.entity.Child;
import com.poliotrack.entity.FieldWorker;
import com.poliotrack.repository.ChildRepository;
import com.poliotrack.repository.FieldWorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.StringWriter;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ChildRepository childRepository;
    private final FieldWorkerRepository fieldWorkerRepository;

    public List<FieldWorker> getAllWorkers() {
        return fieldWorkerRepository.findAll();
    }

    public Optional<FieldWorker> findWorkerById(Long id) {
        return fieldWorkerRepository.findById(id);
    }

    @Transactional
    public FieldWorker saveWorker(WorkerFormDto dto) {
        FieldWorker worker;
        if (dto.getId() != null) {
            worker = fieldWorkerRepository.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("Worker not found: " + dto.getId()));
        } else {
            worker = new FieldWorker();
            long count = fieldWorkerRepository.count() + 1;
            worker.setWorkerId("FW-" + String.format("%04d", count));
        }

        worker.setFullName(dto.getFullName());
        worker.setPhone(dto.getPhone());
        worker.setAssignedArea(dto.getAssignedArea());
        worker.setDistrict(dto.getDistrict());
        worker.setStatus(dto.getStatus() != null ? dto.getStatus() : FieldWorker.WorkerStatus.ACTIVE);

        // Auto-generate avatar initials from name
        String[] parts = dto.getFullName().trim().split("\\s+");
        String initials = parts.length >= 2
                ? "" + parts[0].charAt(0) + parts[parts.length - 1].charAt(0)
                : dto.getFullName().substring(0, Math.min(2, dto.getFullName().length()));
        worker.setAvatarInitials(initials.toUpperCase());

        return fieldWorkerRepository.save(worker);
    }

    @Transactional
    public void deleteWorker(Long id) {
        fieldWorkerRepository.deleteById(id);
    }

    public WorkerFormDto toWorkerDto(FieldWorker worker) {
        WorkerFormDto dto = new WorkerFormDto();
        dto.setId(worker.getId());
        dto.setFullName(worker.getFullName());
        dto.setPhone(worker.getPhone());
        dto.setAssignedArea(worker.getAssignedArea());
        dto.setDistrict(worker.getDistrict());
        dto.setStatus(worker.getStatus());
        return dto;
    }

    public List<VillageStatsDto> getVillageStats() {
        return childRepository.getVaccinationStatsByVillage().stream()
                .map(VillageStatsDto::from)
                .toList();
    }

    public List<String> getMissedAreas() {
        return childRepository.getVaccinationStatsByVillage().stream()
                .map(VillageStatsDto::from)
                .filter(s -> s.getCoveragePercent() < 50.0)
                .map(VillageStatsDto::getVillageName)
                .sorted()
                .toList();
    }

    public String generateCsv() {
        try (StringWriter sw = new StringWriter();
             CSVWriter writer = new CSVWriter(sw)) {

            writer.writeNext(new String[]{
                "Child ID", "Full Name", "Age", "Gender", "Parent Name",
                "Village", "District", "State", "Doses Received",
                "Last Vaccine Date", "Status", "Assigned Worker"
            });

            for (Child child : childRepository.findAll()) {
                writer.writeNext(new String[]{
                    child.getChildId(),
                    child.getFullName(),
                    child.getAgeDisplay(),
                    child.getGender() != null ? child.getGender().name() : "",
                    child.getParentName(),
                    child.getVillage(),
                    child.getDistrict(),
                    child.getState(),
                    String.valueOf(child.getDosesReceived()),
                    child.getLastVaccineDate() != null ? child.getLastVaccineDate().toString() : "",
                    child.getStatus() != null ? child.getStatus().name() : "",
                    child.getAssignedWorker() != null ? child.getAssignedWorker().getFullName() : ""
                });
            }

            return sw.toString();
        } catch (Exception e) {
            throw new RuntimeException("CSV generation failed", e);
        }
    }
}
