package designPatterns.creational.factory;

public class Test {
    public static void main(String[] args) {
        Vehicle car=VehicleFactory.getVehicle(VehicleType.CAR);
        car.start();

        Vehicle bike=VehicleFactory.getVehicle(VehicleType.BIKE);
        bike.start();

        Vehicle truck=VehicleFactory.getVehicle(VehicleType.TRUCK);
        truck.start();
    }
}
