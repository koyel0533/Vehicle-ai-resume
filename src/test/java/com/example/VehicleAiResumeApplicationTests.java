package com.example;

import com.example.entity.Vehicle;
import com.example.service.Impl.VehicleServiceImpl;
import com.example.service.VehicleService;
import lombok.AllArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(properties = "spring.ai.openai.api-key=API_KEY")
class VehicleAiResumeApplicationTests {
    @Autowired
    private  VehicleService vehicleService;
    @Test
    void testAddVehicle() {
        Vehicle vehicle = new Vehicle("10","Truck",9000000.0);
        assertEquals("Truck",vehicleService.addVehicle(vehicle).getName());

    }

    @Test
    void testgetVehicle() {
        Vehicle v=vehicleService.getVehicle("1");
        assertNotNull(v);
    }

    @Test
    void testupdateVehicle() {
        Vehicle v=new  Vehicle("1","Updated car",60000.0);
        assertEquals("Updated car",vehicleService.updateVehicle(v,"1").getName());

    }

    @Test
    void testdeleteVehicle() {
        assertEquals("Deleted Successfully",vehicleService.deleteVehicle("2"));
    }

    @Test
    void testGetVehiclesByPriceRange()
    {
        assertTrue(vehicleService.getVehiclesByPriceRange(500,5446464).size()>0);
    }
    @Test
    void testSearchVehiclesByName()
    {
        assertTrue(vehicleService.searchVehicleByName("bmw").size()>0);
    }

}
