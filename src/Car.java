public final class Car {
    private final String make;
    private final String model;
    private final int year;
    private final Engine engine;
    private final int doors;
    private final boolean sunroof;
    private final String color;

    private Car(Builder builder) {
        this.make = builder.make;
        this.model = builder.model;
        this.year = builder.year;
        this.engine = builder.engine;
        this.doors = builder.doors;
        this.sunroof = builder.sunroof;
        this.color = builder.color;
    }

    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public Engine getEngine() { return engine; }
    public int getDoors() { return doors; }
    public boolean hasSunroof() { return sunroof; }
    public String getColor() { return color; }

    @Override
    public String toString() {
        return "Car{" +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", engine=" + engine +
                ", doors=" + doors +
                ", sunroof=" + sunroof +
                ", color='" + color + '\'' +
                '}';
    }

    public static class Builder {

        private String make;
        private String model;
        private int year;

        private Engine engine = new Engine(0, "Unknown");
        private int doors = 4;
        private boolean sunroof = false;
        private String color = "Unpainted";

        public Builder() {}

        public Builder withMake(String make) {
            this.make = make;
            return this;
        }

        public Builder withModel(String model) {
            this.model = model;
            return this;
        }

        public Builder withYear(int year) {
            this.year = year;
            return this;
        }

        public Builder withEngine(Engine engine) {
            this.engine = engine;
            return this;
        }

        public Builder withDoors(int doors) {
            this.doors = doors;
            return this;
        }

        public Builder withSunroof(boolean sunroof) {
            this.sunroof = sunroof;
            return this;
        }

        public Builder withColor(String color) {
            this.color = color;
            return this;
        }

        public Car build() {
            validateRequiredFields();
            validateDomainRules();
            return new Car(this);
        }

        private void validateRequiredFields() {
            if (isNullOrEmpty(make)) {
                throw new IllegalStateException("make is required");
            }
            if (isNullOrEmpty(model)) {
                throw new IllegalStateException("model is required");
            }
            if (year <= 1885) { // first cars approx late 19th century
                throw new IllegalStateException("year is invalid or missing");
            }
        }

        private void validateDomainRules() {
            if (doors <= 0 || doors > 6) {
                throw new IllegalStateException("doors must be between 1 and 6");
            }
            if (engine == null) {
                throw new IllegalStateException("engine must not be null");
            }
        }

        private boolean isNullOrEmpty(String s) {
            return s == null || s.trim().isEmpty();
        }
    }
}
