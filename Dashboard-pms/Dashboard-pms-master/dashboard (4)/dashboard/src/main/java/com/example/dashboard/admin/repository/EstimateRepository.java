package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.Estimate;
import com.example.dashboard.admin.entity.EstimateStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EstimateRepository extends JpaRepository<Estimate, Long> {
    List<Estimate> findByStatus(EstimateStatus status);
}
