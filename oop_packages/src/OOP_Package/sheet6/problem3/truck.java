package OOP_Package.sheet6.problem3;

public class truck extends vehicle{
    private double cargocapacity;
    public truck (String make, String model, int year, String fueltype, double fuelefficiency,double cargocapacity){
        super (make, model,year,fueltype, fuelefficiency);
        this.cargocapacity=cargocapacity;}
        @Override
        public double calculateFuelEfficiency (){
        return fuelefficiency*1/(1*(cargocapacity/1000));
    }

        @Override
        public double calculateDistance(){
        return calculateFuelEfficiency()*fuelefficiency;
    }

        @Override
        public int getMaxSpeed() {
            return 80;
        }
}
