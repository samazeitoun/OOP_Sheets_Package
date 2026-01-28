package OOP_Package.sheet6.problem3;

public class motorcycle extends vehicle {
    private double enginedisplacement;

    public motorcycle(String make, String model,int year, String fueltype, double fuelefficiency, double enginedisplacement) {
        super(make, model, year, fueltype, fuelefficiency);
        this.enginedisplacement = enginedisplacement;
    }
        @Override
        public double calculateFuelEfficiency() {
            return fuelefficiency * 1 / (1 + (enginedisplacement / 1000));
        }
            @Override
            public double calculateDistance () {
                return calculateFuelEfficiency() * fuelefficiency;
            }
            @Override
            public int getMaxSpeed() {
                return 100;
            }

}
