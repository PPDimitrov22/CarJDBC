package bg.dimitrov.cars.service;

import bg.dimitrov.cars.exception.CarNotFoundException;
import bg.dimitrov.cars.model.Car;
import bg.dimitrov.cars.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Layer between the controllers and the repository. */
@Service
public class CarService {

    private final CarRepository repository;

    public CarService(CarRepository repository) {
        this.repository = repository;
    }

    public List<Car> findAll() {
        return repository.findAll();
    }

    public Car findById(int id) {
        return repository.findById(id).orElseThrow(() -> new CarNotFoundException(id));
    }

    public Car create(Car car) {
        car.setId(null);
        return repository.save(car);
    }

    public Car update(int id, Car car) {
        car.setId(id);
        if (!repository.update(car)) {
            throw new CarNotFoundException(id);
        }
        return car;
    }

    public void delete(int id) {
        if (!repository.deleteById(id)) {
            throw new CarNotFoundException(id);
        }
    }

    public List<Car> findNewerThan(int year) {
        return repository.findByYearAfter(year);
    }
}