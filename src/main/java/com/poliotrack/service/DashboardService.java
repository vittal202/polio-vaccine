package com.poliotrack.service;

import com.poliotrack.dto.DashboardStatsDto;
import com.poliotrack.entity.Child;
import com.poliotrack.repository.ChildRepository;
import com.poliotrack.repository.FieldWorkerRepository;
import com.poliotrack.repository.VaccinationDriveRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.*;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ChildRepository childRepository;
    private final FieldWorkerRepository fieldWorkerRepository;
    private final VaccinationDriveRepository driveRepository;

    public DashboardStatsDto getDashboardStats() {
        DashboardStatsDto stats = new DashboardStatsDto();

        long total = childRepository.count();
        long vaccinated = childRepository.countByStatus(Child.VaccinationStatus.VACCINATED);
        long pending = childRepository.countByStatus(Child.VaccinationStatus.PENDING);
        long missed = childRepository.countByStatus(Child.VaccinationStatus.MISSED);
        long today = childRepository.countByLastVaccineDateBetween(LocalDate.now(), LocalDate.now());

        stats.setTotalChildren(total);
        stats.setVaccinatedToday(today);
        stats.setPendingVaccinations(pending + missed);
        stats.setCoveragePercentage(total > 0 ? (vaccinated * 100.0 / total) : 0);
        stats.setActiveWorkers(fieldWorkerRepository.count());
        stats.setTotalDrives(driveRepository.count());

        // Weekly labels (last 7 days)
        List<String> weekLabels = new ArrayList<>();
        List<Long> weeklyVaccinations = new ArrayList<>();
        LocalDate today7 = LocalDate.now().minusDays(6);
        List<Object[]> weeklyData = childRepository.getWeeklyVaccinationCounts(today7);
        Map<Integer, Long> dayMap = new HashMap<>();
        for (Object[] row : weeklyData) {
            dayMap.put(((Number) row[0]).intValue(), ((Number) row[1]).longValue());
        }

        for (int i = 6; i >= 0; i--) {
            LocalDate d = LocalDate.now().minusDays(i);
            weekLabels.add(d.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.ENGLISH));
            // H2 DAYOFWEEK: 1=Sunday, 2=Monday, ...
            int dow = d.getDayOfWeek().getValue() % 7 + 1;
            weeklyVaccinations.add(dayMap.getOrDefault(dow, 0L));
        }
        stats.setWeekLabels(weekLabels);
        stats.setWeeklyVaccinations(weeklyVaccinations);

        // District coverage
        List<Object[]> districtData = childRepository.getDistrictCoverageStats();
        List<String> districtNames = new ArrayList<>();
        List<Long> districtTotals = new ArrayList<>();
        List<Long> districtVaccinated = new ArrayList<>();
        List<Double> districtCoverage = new ArrayList<>();

        for (Object[] row : districtData) {
            districtNames.add((String) row[0]);
            long tot = ((Number) row[1]).longValue();
            long vac = row[2] != null ? ((Number) row[2]).longValue() : 0L;
            districtTotals.add(tot);
            districtVaccinated.add(vac);
            districtCoverage.add(tot > 0 ? vac * 100.0 / tot : 0.0);
        }
        stats.setDistrictNames(districtNames);
        stats.setDistrictTotals(districtTotals);
        stats.setDistrictVaccinated(districtVaccinated);
        stats.setDistrictCoverage(districtCoverage);

        return stats;
    }
}
