package com.poliotrack.repository;

import com.poliotrack.entity.FieldWorker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FieldWorkerRepository extends JpaRepository<FieldWorker, Long> {
    List<FieldWorker> findByStatus(FieldWorker.WorkerStatus status);
    long countByStatus(FieldWorker.WorkerStatus status);
}
