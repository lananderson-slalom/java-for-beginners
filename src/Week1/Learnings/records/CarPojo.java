package records;

import java.util.Objects;

final public class CarPojo {
    private final int year;
    private final String make;
    private final String model;

    public CarPojo(int year, String make, String model) {
        this.year = year;
        this.make = make;
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other)
            return true;
        if (other == null || other.getClass() != this.getClass())
            return false;
        CarPojo that = (CarPojo) other;
        return this.year == that.year && Objects.equals(this.make, that.make) && Objects.equals(this.model, that.model);
    }

    @Override
    public int hashCode() {
        Objects.hashCode(year, make, model);
    }

    @Override
    public String toString() {
        return "CarPojo[year=" + year + ",make=" + ",model=" + "]";
    }
}
