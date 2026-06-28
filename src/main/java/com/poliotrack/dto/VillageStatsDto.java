package com.poliotrack.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VillageStatsDto {
    private String villageName;
    private long vaccinated;
    private long unvaccinated;
    private double coveragePercent;

    public static VillageStatsDto from(Object[] row) {
        VillageStatsDto dto = new VillageStatsDto();
        dto.setVillageName((String) row[0]);
        dto.setVaccinated(row[1] != null ? ((Number) row[1]).longValue() : 0);
        dto.setUnvaccinated(row[2] != null ? ((Number) row[2]).longValue() : 0);
        long total = dto.getVaccinated() + dto.getUnvaccinated();
        dto.setCoveragePercent(total > 0 ? (dto.getVaccinated() * 100.0 / total) : 0.0);
        return dto;
    }
}
