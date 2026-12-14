package bg.dimitrov.cars.controller;

import bg.dimitrov.cars.exception.CarNotFoundException;
import bg.dimitrov.cars.model.Car;
import bg.dimitrov.cars.service.CarService;
import bg.dimitrov.cars.view.CarView;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/** Console controller: demonstrates all operations on startup. */
@Component
public class DemoRunner implements CommandLineRunner {

    private final CarService service;
    private final CarView view;

    public DemoRunner(CarService service, CarView view) {
        this.service = service;
        this.view = view;
    }

    @Override
    public void run(String... args) {
        view.showTitle("1. findAll");
        view.showCars(service.findAll());

        view.showTitle("2. findById(1)");
        view.showCar(service.findById(1));

        view.showTitle("3. save");
        Car created = service.create(new Car("Honda", "Civic", 2019, 58000));
        view.showCar(created);

        view.showTitle("4. update");
        created.setMileage(61500);
        service.update(created.getId(), created);
        view.showCar(service.findById(created.getId()));

        view.showTitle("5. findByYearAfter(2018)");
        view.showCars(service.findNewerThan(2018));

        view.showTitle("6. deleteById(" + created.getId() + ")");
        service.delete(created.getId());
        view.showCars(service.findAll());

        view.showTitle("7. missing id");
        try {
            service.findById(999);
        } catch (CarNotFoundException e) {
            view.showMessage(e.getMessage());
        }
    }
}