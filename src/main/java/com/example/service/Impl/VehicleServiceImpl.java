package com.example.service.Impl;


import com.example.entity.Vehicle;
import com.example.exception.VehicleException;
import com.example.service.VehicleService;
import org.springframework.boot.SpringApplication;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class VehicleServiceImpl implements VehicleService {
private Map<String,Vehicle> vehicles=new ConcurrentHashMap<>();

    @Override
    public Vehicle addVehicle(Vehicle vehicle) {
          vehicles.put(vehicle.getId(),vehicle);
        return vehicle;
    }

    @Override
    public List<Vehicle> getAllVehicle() {
        return  vehicles.values().stream()
                .toList();

    }
    /*
    @Override
    public List<Vehicle> getAllVehicle_better() {
        return  new ArrayList<>(vehicles.values());

    }
*/
    @Override
    public Vehicle getVehicle(String id) {
       return Optional.ofNullable(vehicles.get(id)).orElseThrow(
               ()->new VehicleException("vehicle not found"+id));

    }

    @Override
    public Vehicle updateVehicle(Vehicle vehicle, String id) {

        return Optional.ofNullable(vehicles.get(id))
                .map(e->
                {
                    e.setName(vehicle.getName());
                    e.setPrice(vehicle.getPrice());
                    //return vehicles.put(id,e);
                    return e;
                }).orElseThrow(()->new VehicleException("vehicle not found"+id));
    }

    @Override
    public String deleteVehicle(String id) {
      return  Optional.ofNullable( vehicles.remove(id))
              .map(v->"Deleted Successfully")
              .orElseThrow(()->new VehicleException("vehicle not found"+id));

    }

    @Override
    public List<Vehicle> getVehiclesByPriceRange(double min, double max) {
        return vehicles.values()
                .stream()
                .filter(r->r.getPrice()>=min && r.getPrice()<=max)
                .sorted(Comparator.comparing(Vehicle::getPrice)).toList();
    }

    @Override
    public List<Vehicle> searchVehicleByName(String keyword) {
        return vehicles.values()
                .stream()
                .filter(s->Optional.ofNullable(s.getName())
                        .map(name->name.toLowerCase().contains(keyword.toLowerCase()))
                        .orElse(false)).toList();
    }
}
