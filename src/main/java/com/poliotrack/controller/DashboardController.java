package com.poliotrack.controller;

import com.poliotrack.dto.DashboardStatsDto;
import com.poliotrack.service.DashboardService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;
    private final ObjectMapper objectMapper;

    @GetMapping
    public String dashboard(Model model) {
        try {
            DashboardStatsDto stats = dashboardService.getDashboardStats();
            model.addAttribute("stats", stats);
            model.addAttribute("weekLabelsJson", objectMapper.writeValueAsString(stats.getWeekLabels()));
            model.addAttribute("weeklyVaccinationsJson", objectMapper.writeValueAsString(stats.getWeeklyVaccinations()));
            model.addAttribute("districtNamesJson", objectMapper.writeValueAsString(stats.getDistrictNames()));
            model.addAttribute("districtVaccinatedJson", objectMapper.writeValueAsString(stats.getDistrictVaccinated()));
            model.addAttribute("districtTotalsJson", objectMapper.writeValueAsString(stats.getDistrictTotals()));
            model.addAttribute("districtCoverageJson", objectMapper.writeValueAsString(stats.getDistrictCoverage()));
            model.addAttribute("activePage", "dashboard");
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "dashboard";
    }
}
