package com.example.demo.services;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.entity.Vehicle;
import com.example.demo.repository.VehicleRepository;

@Service
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    public Vehicle addVehicle(Vehicle vehicle) {
        validateManufacturingYear(vehicle);
        vehicle.setVehicleId(null);
        return repository.save(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return repository.findAll();
    }

    public Vehicle getVehicleById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Vehicle not found: " + id
                ));
    }

    public Vehicle updateVehicle(Integer id, Vehicle updatedVehicle) {
        validateManufacturingYear(updatedVehicle);

        Vehicle vehicle = getVehicleById(id);
        vehicle.setBrand(updatedVehicle.getBrand());
        vehicle.setModel(updatedVehicle.getModel());
        vehicle.setVehicleType(updatedVehicle.getVehicleType());
        vehicle.setFuelType(updatedVehicle.getFuelType());
        vehicle.setManufacturingYear(updatedVehicle.getManufacturingYear());
        vehicle.setPrice(updatedVehicle.getPrice());
        vehicle.setRegistrationNumber(updatedVehicle.getRegistrationNumber());

        return repository.save(vehicle);
    }

    public void deleteVehicle(Integer id) {
        Vehicle vehicle = getVehicleById(id);
        repository.delete(vehicle);
    }

    public List<Vehicle> searchByBrand(String brand) {
        return repository.findByBrandContainingIgnoreCase(brand);
    }

    public List<Vehicle> filterByFuelType(String fuelType) {
        return repository.findByFuelTypeIgnoreCase(fuelType);
    }

    public List<Vehicle> findByPriceRange(BigDecimal min, BigDecimal max) {
        if (min.compareTo(max) > 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Minimum price must not exceed maximum price"
            );
        }

        return repository.findByPriceBetween(min, max);
    }

    private void validateManufacturingYear(Vehicle vehicle) {
        if (vehicle.getManufacturingYear() != null
                && vehicle.getManufacturingYear() > Year.now().getValue()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Manufacturing year cannot be in the future"
            );
        }
    }
}