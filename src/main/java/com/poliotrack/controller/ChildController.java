package com.poliotrack.controller;

import com.poliotrack.dto.ChildFormDto;
import com.poliotrack.entity.Child;
import com.poliotrack.entity.FieldWorker;
import com.poliotrack.repository.FieldWorkerRepository;
import com.poliotrack.service.ChildService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/children")
@RequiredArgsConstructor
public class ChildController {

    private final ChildService childService;
    private final FieldWorkerRepository fieldWorkerRepository;

    @GetMapping
    public String listChildren(@RequestParam(defaultValue = "") String search,
                               @RequestParam(defaultValue = "") String district,
                               @RequestParam(required = false) Child.VaccinationStatus status,
                               @RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "10") int size,
                               Model model) {
        Page<Child> children = childService.getChildren(search, district, status, page, size);
        model.addAttribute("children", children);
        model.addAttribute("search", search);
        model.addAttribute("district", district);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("districts", childService.getAllDistricts());
        model.addAttribute("statuses", Child.VaccinationStatus.values());
        model.addAttribute("activePage", "children");
        return "children";
    }

    @GetMapping("/new")
    public String newChildForm(Model model) {
        model.addAttribute("childForm", new ChildFormDto());
        model.addAttribute("workers", fieldWorkerRepository.findAll());
        model.addAttribute("statuses", Child.VaccinationStatus.values());
        model.addAttribute("genders", Child.Gender.values());
        model.addAttribute("activePage", "children");
        model.addAttribute("isEdit", false);
        return "child-form";
    }

    @GetMapping("/{id}/edit")
    public String editChildForm(@PathVariable Long id, Model model) {
        Child child = childService.findById(id)
                .orElseThrow(() -> new RuntimeException("Child not found"));
        model.addAttribute("childForm", childService.toDto(child));
        model.addAttribute("workers", fieldWorkerRepository.findAll());
        model.addAttribute("statuses", Child.VaccinationStatus.values());
        model.addAttribute("genders", Child.Gender.values());
        model.addAttribute("activePage", "children");
        model.addAttribute("isEdit", true);
        return "child-form";
    }

    @PostMapping("/save")
    public String saveChild(@Valid @ModelAttribute("childForm") ChildFormDto dto,
                            BindingResult result,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("workers", fieldWorkerRepository.findAll());
            model.addAttribute("statuses", Child.VaccinationStatus.values());
            model.addAttribute("genders", Child.Gender.values());
            model.addAttribute("activePage", "children");
            model.addAttribute("isEdit", dto.getId() != null);
            return "child-form";
        }
        childService.saveChild(dto);
        redirectAttributes.addFlashAttribute("successMsg",
                dto.getId() != null ? "Child record updated successfully!" : "Child registered successfully!");
        return "redirect:/children";
    }

    @PostMapping("/{id}/delete")
    public String deleteChild(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        childService.deleteChild(id);
        redirectAttributes.addFlashAttribute("successMsg", "Child record deleted successfully.");
        return "redirect:/children";
    }
}
