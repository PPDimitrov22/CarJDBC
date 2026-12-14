package bg.dimitrov.cars.exception;

public class CarNotFoundException extends RuntimeException {

    public CarNotFoundException(int id) {
        super("Car with id " + id + " does not exist");
    }
}
