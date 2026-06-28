package com.poliotrack.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.poliotrack.dto.VillageStatsDto;
import com.poliotrack.dto.WorkerFormDto;
import com.poliotrack.entity.FieldWorker;
import com.poliotrack.service.ReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/field-workers")
@RequiredArgsConstructor
public class FieldWorkerController {

    private final ReportService reportService;
    private final ObjectMapper objectMapper;

    // ── List / Reports ──
    @GetMapping
    public String fieldWorkersPage(Model model) {
        try {
            List<FieldWorker> workers = reportService.getAllWorkers();
            List<VillageStatsDto> villageStats = reportService.getVillageStats();
            List<String> missedAreas = reportService.getMissedAreas();

            model.addAttribute("workers", workers);
            model.addAttribute("villageStats", villageStats);
            model.addAttribute("missedAreas", missedAreas);

            List<String> villageNames = villageStats.stream().map(VillageStatsDto::getVillageName).toList();
            List<Long> vaccinated = villageStats.stream().map(VillageStatsDto::getVaccinated).toList();
            List<Long> unvaccinated = villageStats.stream().map(VillageStatsDto::getUnvaccinated).toList();

            model.addAttribute("villageNamesJson", objectMapper.writeValueAsString(villageNames));
            model.addAttribute("vaccinatedJson", objectMapper.writeValueAsString(vaccinated));
            model.addAttribute("unvaccinatedJson", objectMapper.writeValueAsString(unvaccinated));
            model.addAttribute("activePage", "fieldworkers");
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "field-workers";
    }

    // ── Add Worker ──
    @GetMapping("/new")
    public String newWorkerForm(Model model) {
        model.addAttribute("workerForm", new WorkerFormDto());
        model.addAttribute("workerStatuses", FieldWorker.WorkerStatus.values());
        model.addAttribute("activePage", "fieldworkers");
        model.addAttribute("isEdit", false);
        return "worker-form";
    }

    // ── Edit Worker ──
    @GetMapping("/{id}/edit")
    public String editWorkerForm(@PathVariable Long id, Model model) {
        FieldWorker worker = reportService.findWorkerById(id)
                .orElseThrow(() -> new RuntimeException("Worker not found: " + id));
        model.addAttribute("workerForm", reportService.toWorkerDto(worker));
        model.addAttribute("workerStatuses", FieldWorker.WorkerStatus.values());
        model.addAttribute("activePage", "fieldworkers");
        model.addAttribute("isEdit", true);
        return "worker-form";
    }

    // ── Save Worker ──
    @PostMapping("/save")
    public String saveWorker(@Valid @ModelAttribute("workerForm") WorkerFormDto dto,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("workerStatuses", FieldWorker.WorkerStatus.values());
            model.addAttribute("activePage", "fieldworkers");
            model.addAttribute("isEdit", dto.getId() != null);
            return "worker-form";
        }
        reportService.saveWorker(dto);
        redirectAttributes.addFlashAttribute("successMsg",
                dto.getId() != null ? "Worker updated successfully!" : "Worker registered successfully!");
        return "redirect:/field-workers";
    }

    // ── Delete Worker ──
    @PostMapping("/{id}/delete")
    public String deleteWorker(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        reportService.deleteWorker(id);
        redirectAttributes.addFlashAttribute("successMsg", "Worker removed.");
        return "redirect:/field-workers";
    }

    // ── CSV Export ──
    @GetMapping("/export/csv")
    public ResponseEntity<byte[]> exportCsv() {
        String csv = reportService.generateCsv();
        byte[] bytes = csv.getBytes();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"polio-vaccination-report-" + LocalDate.now() + ".csv\"")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(bytes);
    }
}
