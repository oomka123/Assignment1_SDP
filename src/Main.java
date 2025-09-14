public class Main {
    public static void main(String[] args) {
        Car sport = CarDirector.buildSportCompact();
        System.out.println(sport);

        Car familySedan = CarDirector.buildFamilySedan();
        System.out.println(familySedan);

        Car custom = new Car.Builder()
                .withMake("Toyota")
                .withModel("Camry")
                .withYear(2023)
                .withEngine(new Engine(203, "2.5L I4"))
                .withDoors(4)
                .withSunroof(true)
                .withColor("White Pearl")
                .build();

        System.out.println(custom);

        System.out.println(sport.getEngine().getHorsepower() + " " + sport.getEngine().getType());
    }

}