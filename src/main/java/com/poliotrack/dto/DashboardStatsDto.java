package com.poliotrack.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatsDto {
    private long totalChildren;
    private long vaccinatedToday;
    private long pendingVaccinations;
    private double coveragePercentage;
    private long activeWorkers;
    private long totalDrives;

    // Chart data
    private List<String> weekLabels;
    private List<Long> weeklyVaccinations;

    // District data for heatmap
    private List<String> districtNames;
    private List<Long> districtTotals;
    private List<Long> districtVaccinated;
    private List<Double> districtCoverage;

    // Recent activity
    private Map<String, Object> recentActivity;
}
