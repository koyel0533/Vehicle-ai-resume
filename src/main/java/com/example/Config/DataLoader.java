package com.example.Config;


import com.example.entity.Vehicle;
import com.example.service.VehicleService;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
//component
@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner localdata(VehicleService vehicleService) {
        return args -> {
            vehicleService.addVehicle(new Vehicle("1","Audi",5446464.00));
                    vehicleService.addVehicle(new Vehicle("2","BMW",2446464.00));

                    vehicleService.addVehicle(new Vehicle("3","Mercedesee",3446464.00));


        };
    }
}
