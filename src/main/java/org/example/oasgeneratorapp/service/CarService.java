package org.example.oasgeneratorapp.service;

import org.example.oasgeneratorapp.model.Car;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {

    static List<Car> cars = new ArrayList<>(
            List.of(new Car("Toyota", "Red"), new Car("Honda", "Blue"))
    );

    public List<Car> getCars() {
        return cars;
    }

    public Car createCar(Car car){
        cars.add(car);
        return car;
    }
}
