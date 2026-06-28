package com.poliotrack.controller;

import com.poliotrack.dto.DriveFormDto;
import com.poliotrack.entity.VaccinationDrive;
import com.poliotrack.entity.VaccinationRecord;
import com.poliotrack.repository.FieldWorkerRepository;
import com.poliotrack.service.VaccinationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/vaccination")
@RequiredArgsConstructor
public class VaccinationController {

    private final VaccinationService vaccinationService;
    private final FieldWorkerRepository fieldWorkerRepository;

    @GetMapping
    public String vaccinationPage(@RequestParam(defaultValue = "drives") String tab, Model model) {
        List<VaccinationDrive> upcomingDrives = vaccinationService.getUpcomingDrives();
        List<VaccinationRecord> records = vaccinationService.getAllRecords();
        model.addAttribute("upcomingDrives", upcomingDrives);
        model.addAttribute("records", records);
        model.addAttribute("activeTab", tab);
        model.addAttribute("activePage", "vaccination");
        return "vaccination";
    }

    // ── Add Drive ──
    @GetMapping("/drives/new")
    public String newDriveForm(Model model) {
        model.addAttribute("driveForm", new DriveFormDto());
        model.addAttribute("workers", fieldWorkerRepository.findAll());
        model.addAttribute("driveStatuses", VaccinationDrive.DriveStatus.values());
        model.addAttribute("activePage", "vaccination");
        model.addAttribute("isEdit", false);
        return "drive-form";
    }

    // ── Edit Drive ──
    @GetMapping("/drives/{id}/edit")
    public String editDriveForm(@PathVariable Long id, Model model) {
        VaccinationDrive drive = vaccinationService.findDriveById(id)
                .orElseThrow(() -> new RuntimeException("Drive not found: " + id));
        model.addAttribute("driveForm", vaccinationService.toDriveDto(drive));
        model.addAttribute("workers", fieldWorkerRepository.findAll());
        model.addAttribute("driveStatuses", VaccinationDrive.DriveStatus.values());
        model.addAttribute("activePage", "vaccination");
        model.addAttribute("isEdit", true);
        return "drive-form";
    }

    // ── Save Drive ──
    @PostMapping("/drives/save")
    public String saveDrive(@Valid @ModelAttribute("driveForm") DriveFormDto dto,
                            BindingResult result,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("workers", fieldWorkerRepository.findAll());
            model.addAttribute("driveStatuses", VaccinationDrive.DriveStatus.values());
            model.addAttribute("activePage", "vaccination");
            model.addAttribute("isEdit", dto.getId() != null);
            return "drive-form";
        }
        vaccinationService.saveDrive(dto);
        redirectAttributes.addFlashAttribute("successMsg",
                dto.getId() != null ? "Drive updated successfully!" : "Drive scheduled successfully!");
        return "redirect:/vaccination?tab=drives";
    }

    // ── Delete Drive ──
    @PostMapping("/drives/{id}/delete")
    public String deleteDrive(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        vaccinationService.deleteDrive(id);
        redirectAttributes.addFlashAttribute("successMsg", "Drive deleted.");
        return "redirect:/vaccination?tab=drives";
    }
}
