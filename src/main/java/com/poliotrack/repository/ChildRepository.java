package com.poliotrack.repository;

import com.poliotrack.entity.Child;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ChildRepository extends JpaRepository<Child, Long> {

    Page<Child> findByDistrictContainingIgnoreCaseOrVillageContainingIgnoreCaseOrFullNameContainingIgnoreCase(
            String district, String village, String name, Pageable pageable);

    Page<Child> findByStatus(Child.VaccinationStatus status, Pageable pageable);

    Page<Child> findByDistrict(String district, Pageable pageable);

    long countByStatus(Child.VaccinationStatus status);

    long countByLastVaccineDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT c.district, COUNT(c) FROM Child c GROUP BY c.district")
    List<Object[]> countByDistrict();

    @Query("SELECT c.village, " +
           "SUM(CASE WHEN c.status = 'VACCINATED' THEN 1 ELSE 0 END), " +
           "SUM(CASE WHEN c.status != 'VACCINATED' THEN 1 ELSE 0 END) " +
           "FROM Child c GROUP BY c.village ORDER BY c.village")
    List<Object[]> getVaccinationStatsByVillage();

    @Query("SELECT FUNCTION('DAYOFWEEK', c.lastVaccineDate), COUNT(c) " +
           "FROM Child c " +
           "WHERE c.lastVaccineDate >= :startDate AND c.status = 'VACCINATED' " +
           "GROUP BY FUNCTION('DAYOFWEEK', c.lastVaccineDate) " +
           "ORDER BY FUNCTION('DAYOFWEEK', c.lastVaccineDate)")
    List<Object[]> getWeeklyVaccinationCounts(@Param("startDate") LocalDate startDate);

    @Query("SELECT c.district, " +
           "COUNT(c), " +
           "SUM(CASE WHEN c.status = 'VACCINATED' THEN 1 ELSE 0 END) " +
           "FROM Child c GROUP BY c.district")
    List<Object[]> getDistrictCoverageStats();

    Page<Child> findAll(Pageable pageable);

    @Query("SELECT c FROM Child c WHERE " +
           "(:search IS NULL OR LOWER(c.fullName) LIKE LOWER(CONCAT('%',:search,'%')) OR " +
           "LOWER(c.village) LIKE LOWER(CONCAT('%',:search,'%'))) AND " +
           "(:district IS NULL OR c.district = :district) AND " +
           "(:status IS NULL OR c.status = :status)")
    Page<Child> searchAndFilter(@Param("search") String search,
                                @Param("district") String district,
                                @Param("status") Child.VaccinationStatus status,
                                Pageable pageable);

    List<Child> findTop10ByOrderByCreatedDateDesc();
}
