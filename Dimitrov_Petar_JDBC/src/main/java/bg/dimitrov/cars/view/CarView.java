package bg.dimitrov.cars.view;
import bg.dimitrov.cars.model.Car;
import org.springframework.stereotype.Component;
import java.util.List;

/** Console view. The view of the REST API is the JSON response. */
@Component
public class CarView {
    public void showTitle(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
    public void showCar(Car car) {
        System.out.println(car);
    }
    public void showCars(List<Car> cars) {
        if (cars.isEmpty()) {
            System.out.println("(no cars)");
        }
        cars.forEach(this::showCar);
    }
    public void showMessage(String message) {
        System.out.println(message);
    }
}