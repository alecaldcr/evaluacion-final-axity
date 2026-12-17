package com.vehiclerental.backend.repository;

import com.vehiclerental.backend.entity.VehicleCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleCategoryRepository extends JpaRepository<VehicleCategory, Integer> {
}
