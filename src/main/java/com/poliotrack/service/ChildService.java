package com.poliotrack.service;

import com.poliotrack.dto.ChildFormDto;
import com.poliotrack.entity.Child;
import com.poliotrack.entity.FieldWorker;
import com.poliotrack.repository.ChildRepository;
import com.poliotrack.repository.FieldWorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ChildService {

    private final ChildRepository childRepository;
    private final FieldWorkerRepository fieldWorkerRepository;

    public Page<Child> getChildren(String search, String district,
                                   Child.VaccinationStatus status, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by("createdDate").descending());
        String s = (search != null && !search.isBlank()) ? search : null;
        String d = (district != null && !district.isBlank()) ? district : null;
        return childRepository.searchAndFilter(s, d, status, pageable);
    }

    public Optional<Child> findById(Long id) {
        return childRepository.findById(id);
    }

    @Transactional
    public Child saveChild(ChildFormDto dto) {
        Child child;
        if (dto.getId() != null) {
            child = childRepository.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("Child not found: " + dto.getId()));
        } else {
            child = new Child();
            child.setChildId("CHD-" + String.format("%04d", childRepository.count() + 1));
        }

        child.setFullName(dto.getFullName());
        child.setDateOfBirth(dto.getDateOfBirth());
        child.setGender(dto.getGender());
        child.setParentName(dto.getParentName());
        child.setParentPhone(dto.getParentPhone());
        child.setVillage(dto.getVillage());
        child.setDistrict(dto.getDistrict());
        child.setState(dto.getState());
        child.setDosesReceived(dto.getDosesReceived() != null ? dto.getDosesReceived() : 0);
        child.setLastVaccineDate(dto.getLastVaccineDate());
        child.setNotes(dto.getNotes());
        child.setStatus(dto.getStatus() != null ? dto.getStatus() : Child.VaccinationStatus.PENDING);

        if (dto.getAssignedWorkerId() != null) {
            fieldWorkerRepository.findById(dto.getAssignedWorkerId())
                    .ifPresent(child::setAssignedWorker);
        }

        return childRepository.save(child);
    }

    @Transactional
    public void deleteChild(Long id) {
        childRepository.deleteById(id);
    }

    public ChildFormDto toDto(Child child) {
        ChildFormDto dto = new ChildFormDto();
        dto.setId(child.getId());
        dto.setFullName(child.getFullName());
        dto.setDateOfBirth(child.getDateOfBirth());
        dto.setGender(child.getGender());
        dto.setParentName(child.getParentName());
        dto.setParentPhone(child.getParentPhone());
        dto.setVillage(child.getVillage());
        dto.setDistrict(child.getDistrict());
        dto.setState(child.getState());
        dto.setDosesReceived(child.getDosesReceived());
        dto.setLastVaccineDate(child.getLastVaccineDate());
        dto.setNotes(child.getNotes());
        dto.setStatus(child.getStatus());
        if (child.getAssignedWorker() != null) {
            dto.setAssignedWorkerId(child.getAssignedWorker().getId());
        }
        return dto;
    }

    public List<String> getAllDistricts() {
        return childRepository.findAll().stream()
                .map(Child::getDistrict)
                .distinct()
                .sorted()
                .toList();
    }
}
