DROP TABLE IF EXISTS cars;

CREATE TABLE cars (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    brand VARCHAR(50) NOT NULL CHECK (TRIM(brand) <> ''),
    model VARCHAR(50) NOT NULL CHECK (TRIM(model) <> ''),
    -- YEAR is a reserved word in H2, so the column is production_year
    production_year INT         NOT NULL CHECK (production_year >= 1886),
    mileage         INT         NOT NULL CHECK (mileage >= 0)
);
