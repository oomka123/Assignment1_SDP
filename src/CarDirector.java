public final class CarDirector {

    private CarDirector() {
    }

    public static Car buildSportCompact() {
        return new Car.Builder()
                .withMake("Bugatti")
                .withModel("Chiron")
                .withYear(2023)
                .withEngine(new Engine(1500, "8.0L Quad-Turbo W16"))
                .withDoors(2)
                .withSunroof(false)
                .withColor("Blue Carbon")
                .build();
    }

    public static Car buildFamilySedan() {
        return new Car.Builder()
                .withMake("Toyota")
                .withModel("Sienna")
                .withYear(2023)
                .withEngine(new Engine(245, "2.5L Hybrid I4"))
                .withDoors(5)
                .withSunroof(true)
                .withColor("Silver Metallic")
                .build();
    }

}
