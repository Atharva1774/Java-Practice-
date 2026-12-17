package com.example.demo.repository;

import com.example.demo.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    List<Vehicle> findByBrandContainingIgnoreCase(String brand);

    List<Vehicle> findByFuelTypeIgnoreCase(String fuelType);

    List<Vehicle> findByPriceBetween(BigDecimal min, BigDecimal max);
}