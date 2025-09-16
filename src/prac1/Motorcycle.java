package prac1;
import java.util.ArrayList;
import java.util.List;


class Motorcycle extends Vehicle {
    private String type;
    private boolean hasSidecar;

    public Motorcycle(String brand, String model, int year, String type, boolean hasSidecar) {
        super(brand, model, year);
        this.type = type;
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Мотоцикл " + toString() + " завелся.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Мотоцикл " + toString() + " заглушен.");
    }

    @Override
    public String toString() {
        return super.toString() + " [Motorcycle, type=" + type + ", sidecar=" + hasSidecar + "]";
    }
}

