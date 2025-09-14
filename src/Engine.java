public final class Engine {
    private final int horsepower;
    private final String type;

    public Engine(int horsepower, String type) {
        if (horsepower < 0) {
            throw new IllegalArgumentException("horsepower cannot be negative");
        }
        this.horsepower = horsepower;
        this.type = type == null ? "Unknown" : type;
    }

    public int getHorsepower() { return horsepower; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return "Engine{" + "hp=" + horsepower + ", type='" + type + '\'' + '}';
    }
}
