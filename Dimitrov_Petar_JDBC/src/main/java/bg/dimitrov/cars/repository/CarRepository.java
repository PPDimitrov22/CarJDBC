package bg.dimitrov.cars.repository;

import bg.dimitrov.cars.model.Car;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

@Repository
public class CarRepository {

    private static final String SELECT =
            "SELECT id, brand, model, production_year, mileage FROM cars";

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Car> rowMapper = new CarRowMapper();

    public CarRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Car> findAll() {
        return jdbcTemplate.query(SELECT + " ORDER BY id", rowMapper);
    }

    public Optional<Car> findById(int id) {
        return jdbcTemplate.query(SELECT + " WHERE id = ?", rowMapper, id)
                .stream()
                .findFirst();
    }
    /** Inserts the car and returns it with the generated id. */
    public Car save(Car car) {
        String sql = "INSERT INTO cars (brand, model, production_year, mileage) VALUES (?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});
            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModel());
            ps.setInt(3, car.getYear());
            ps.setInt(4, car.getMileage());
            return ps;
        }, keyHolder);

        car.setId(keyHolder.getKey().intValue());
        return car;
    }

    /** Returns false if there is no car with this id. */
    public boolean update(Car car) {
        String sql = "UPDATE cars SET brand = ?, model = ?, production_year = ?, mileage = ? WHERE id = ?";
        return jdbcTemplate.update(sql,
                car.getBrand(), car.getModel(), car.getYear(), car.getMileage(), car.getId()) > 0;
    }

    /** Returns false if there is no car with this id. */
    public boolean deleteById(int id) {
        return jdbcTemplate.update("DELETE FROM cars WHERE id = ?", id) > 0;
    }

    /** Own search method: cars produced after the given year. */
    public List<Car> findByYearAfter(int year) {
        return jdbcTemplate.query(
                SELECT + " WHERE production_year > ? ORDER BY production_year", rowMapper, year);
    }
}