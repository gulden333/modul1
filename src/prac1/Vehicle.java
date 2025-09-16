package prac1;

import java.util.ArrayList;
import java.util.List;

// ====== Базовый класс ======
abstract class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    @Override
    public String toString() {
        return year + " " + brand + " " + model;
    }
}

