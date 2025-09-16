package prac1;
import java.util.ArrayList;
import java.util.List;

class Car extends Vehicle {
    private int doors;
    private String transmission;

    public Car(String brand, String model, int year, int doors, String transmission) {
        super(brand, model, year);
        this.doors = doors;
        this.transmission = transmission;
    }

    @Override
    public void startEngine() {
        System.out.println("Автомобиль " + toString() + " завелся.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Автомобиль " + toString() + " заглушен.");
    }

    @Override
    public String toString() {
        return super.toString() + " [Car, doors=" + doors + ", transmission=" + transmission + "]";
    }
}

