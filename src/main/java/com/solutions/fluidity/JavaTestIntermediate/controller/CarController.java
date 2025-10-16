package com.solutions.fluidity.JavaTestIntermediate.controller;

import com.solutions.fluidity.JavaTestIntermediate.domain.CarDto;
import com.solutions.fluidity.JavaTestIntermediate.service.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/car")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }


    @PostMapping("/addCargo")
    public ResponseEntity<String> addCargo(@RequestBody CarDto car, @RequestParam int kgs) {
        carService.addCargo(car, kgs);
        return ResponseEntity.ok("Cargo successfully added");
    }

    @PostMapping("/fillUpPetrol/{carId}")
    public ResponseEntity<String> fillUpPetrol(@PathVariable long carId) {
        carService.fillUpPetrol(carId);
        return ResponseEntity.ok("Petrol successfully filled");
    }

    @PostMapping("/changeOil/{carId}")
    public ResponseEntity<String> changeOil(@PathVariable long carId) {
        carService.changeOil(carId);
        return ResponseEntity.ok("Oil successfully changed");
    }

    @PostMapping("/drive/{carId}")
    public ResponseEntity<String> drive(@PathVariable long carId) {
        carService.drive(carId);
        return ResponseEntity.ok("Car successfully driven");
    }

    @PostMapping("/printStats/{carId}")
    public ResponseEntity<String> printStats(@PathVariable long carId) {
        carService.printStats(carId);
        return ResponseEntity.ok("Car stats successfully printed");
    }
}
