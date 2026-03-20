package designPatterns.creational.factory;

public class VehicleFactory {
    public static Vehicle getVehicle(VehicleType type){
        switch(type){
            case CAR:
                return new Car();
            case BIKE:
                return new Bike();
            case TRUCK:
                return new Truck();
            default:
                throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}
