package OOP_Package.sheet6.problem3;

public class Main {
    public static void main(String[] args) {

        truck t = new truck("Ford", "F-150", 2020, "Diesel", 12.0, 2000);
        motorcycle m = new motorcycle("Honda", "CBR600RR", 2022, "Petrol", 20.0, 600);

        System.out.println("=== TRUCK DETAILS ===");
        System.out.println("Fuel Efficiency: " + t.calculateFuelEfficiency());
        System.out.println("Distance Traveled: " + t.calculateDistance());
        System.out.println("Max Speed: " + t.getMaxSpeed());
        System.out.println();

        System.out.println("=== MOTORCYCLE DETAILS ===");
        System.out.println("Fuel Efficiency: " + m.calculateFuelEfficiency());
        System.out.println("Distance Traveled: " + m.calculateDistance());
        System.out.println("Max Speed: " + m.getMaxSpeed());
    }
}