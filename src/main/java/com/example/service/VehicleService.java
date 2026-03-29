package com.example.service;

import com.example.entity.Vehicle;

import java.util.List;

public interface VehicleService {
    Vehicle addVehicle(Vehicle vehicle);
    List<Vehicle> getAllVehicle();
    Vehicle getVehicle(String id);
    Vehicle updateVehicle(Vehicle vehicle, String id);
    String deleteVehicle(String id);
    List<Vehicle> getVehiclesByPriceRange(double min,double max);
    List<Vehicle> searchVehicleByName(String keyword);

}
