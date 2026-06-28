package com.poliotrack.repository;

import com.poliotrack.entity.VaccinationRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VaccinationRecordRepository extends JpaRepository<VaccinationRecord, Long> {
    List<VaccinationRecord> findByChildId(Long childId);

    @Query("SELECT vr FROM VaccinationRecord vr JOIN FETCH vr.child JOIN FETCH vr.administeredBy ORDER BY vr.vaccinationDate DESC")
    List<VaccinationRecord> findAllWithDetails();

    @Query("SELECT vr FROM VaccinationRecord vr " +
           "WHERE vr.child.id = :childId " +
           "ORDER BY vr.doseNumber ASC")
    List<VaccinationRecord> findByChildIdOrdered(@Param("childId") Long childId);
}
