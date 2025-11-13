package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.ThemeSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ThemeSettingsRepository extends JpaRepository<ThemeSettings, Long> {
}
