package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.EmailSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmailSettingsRepository extends JpaRepository<EmailSettings, Long> {
}
