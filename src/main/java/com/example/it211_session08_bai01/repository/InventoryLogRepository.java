package com.example.it211_session08_bai01.repository;

import com.example.it211_session08_bai01.model.entity.InventoryLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryLogRepository extends JpaRepository<InventoryLog, Long> {
}