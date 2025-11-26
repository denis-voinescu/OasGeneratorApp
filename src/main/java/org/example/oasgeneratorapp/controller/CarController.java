package org.example.oasgeneratorapp.controller;

import org.example.oasgeneratorapp.model.Car;
import org.example.oasgeneratorapp.service.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("api/v1/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public ResponseEntity<List<Car>> getCars(){
        return ResponseEntity.ok(carService.getCars());
    }

    @PostMapping
    public ResponseEntity<Car> createCar(Car car){
        return ResponseEntity.ok(carService.createCar(car));
    }
}
