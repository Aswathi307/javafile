abstract class Vehicle {

    abstract void calculateSpeed(double distance, double time);
    abstract void calculateVelocity(double displacement, double time);
}

class Car extends Vehicle {

    @Override
    void calculateSpeed(double distance, double time) {
        double speed = distance / time;
        System.out.println("Car Speed: " + speed + " km/h");
    }

    @Override
    void calculateVelocity(double displacement, double time) {
        double velocity = displacement / time;
        System.out.println("Car Velocity: " + velocity + " km/h (forward)");
    }
}
class Bike extends Vehicle {

    @Override
    void calculateSpeed(double distance, double time) {
        double speed = distance / time;
        System.out.println("Bike Speed: " + speed + " km/h");
    }

    @Override
    void calculateVelocity(double displacement, double time) {
        double velocity = displacement / time;
        System.out.println("Bike Velocity: " + velocity + " km/h (forward)");
    }
}
public class AbstractVehicleDemo {

    public static void main(String[] args) {

        Vehicle car = new Car();
        Vehicle bike = new Bike();

        car.calculateSpeed(120, 2);       
        car.calculateVelocity(100, 2);

        bike.calculateSpeed(60, 1.5);
        bike.calculateVelocity(50, 1.5);
    }
}
