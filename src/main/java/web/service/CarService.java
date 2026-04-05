package web.service;

import org.springframework.stereotype.Component;
import web.model.Car;
import java.util.ArrayList;
import java.util.List;

@Component
public class CarService {
    List<Car> cars;

    public CarService() {
        cars = new ArrayList<>();
        cars.add(new Car("BMW", 2010, "green"));
        cars.add(new Car("AUDI", 2015, "red"));
        cars.add(new Car("KIA", 2020, "blue"));
        cars.add(new Car("MERCEDES", 1995, "black"));
        cars.add(new Car("VOLVO", 2023, "white"));
    }

    public List<Car> getCars(Integer count) {
        if (count == null || count >= 5) {
            return cars;
        } else {
            return cars.subList(0, count);
        }
    }
}


