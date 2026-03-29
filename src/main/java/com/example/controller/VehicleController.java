package com.example.controller;



import com.example.entity.Vehicle;
import com.example.service.Impl.GroqAPIService;
import com.example.service.Impl.OpenAIService;
import com.example.service.VehicleService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("vehicles")

public class VehicleController {
     @Autowired
    private GroqAPIService groqAPIService;
     @Autowired
    private VehicleService vehicleService;

    @PostMapping
    public Vehicle createVehicle(@RequestBody Vehicle vehicle){
        return vehicleService.addVehicle(vehicle);
    }
    @GetMapping
    public List<Vehicle> getVehicle()
    {
        return vehicleService.getAllVehicle();
    }
    @GetMapping("{id}")
    public Vehicle getVehicleById(@PathVariable String id){
        return vehicleService.getVehicle(id);
    }
    @PutMapping
    public Vehicle updateVehicle(@RequestBody Vehicle vehicle,@PathVariable String id){
        return vehicleService.updateVehicle(vehicle,id);
    }

    @DeleteMapping("{id}")
    public String deleteVehicleById(@PathVariable String id){
        return vehicleService.deleteVehicle(id);
    }


    @GetMapping("ai/{id}")
    public String getVehicleSuggestOpenai(@PathVariable String id)
    {
        Vehicle vehicle = vehicleService.getVehicle(id);
        return groqAPIService.askAI("Give Description of the Vehicle"+vehicle.getName());
    }

    @GetMapping("/price")
    public List<Vehicle> getVehicleByPrice(@RequestParam double min,@RequestParam double max){
        return vehicleService.getVehiclesByPriceRange(min,max);
    }

    @GetMapping("/search")
    public List<Vehicle> searchByName(@RequestParam String keyword){
        return vehicleService.searchVehicleByName(keyword);
    }









}
