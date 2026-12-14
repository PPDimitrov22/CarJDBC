package bg.dimitrov.cars.controller;

import bg.dimitrov.cars.model.Car;
import bg.dimitrov.cars.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService service;

    public CarController(CarService service) {
        this.service = service;
    }

    @GetMapping
    public List<Car> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Car getById(@PathVariable("id") int id) {
        return service.findById(id);
    }

    @GetMapping("/newer-than/{year}")
    public List<Car> getNewerThan(@PathVariable("year") int year) {
        return service.findNewerThan(year);
    }

    @PostMapping
    public ResponseEntity<Car> create(@RequestBody Car car) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(car));
    }

    @PutMapping("/{id}")
    public Car update(@PathVariable("id") int id, @RequestBody Car car) {
        return service.update(id, car);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") int id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}