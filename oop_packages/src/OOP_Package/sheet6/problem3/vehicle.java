package OOP_Package.sheet6.problem3;

public class vehicle {
    protected String make;
    protected String model;
    protected int year;
    protected String fueltype;
    protected double fuelefficiency;
    public vehicle( String make, String model, int year, String fueltype, double fuelefficiency) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fueltype = fueltype;
        this.fuelefficiency = fuelefficiency;
    }
    public double calculateFuelEfficiency (){
        return fuelefficiency;
    }
        public double calculateDistance() {
            return calculateFuelEfficiency() * fuelefficiency;
        }
        public int getMaxSpeed() {
            return 0;
        }
}
