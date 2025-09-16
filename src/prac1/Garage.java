package prac1;
import java.util.ArrayList;
import java.util.List;

class Garage {
    private List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
        System.out.println(v + " добавлен в гараж.");
    }

    public void removeVehicle(Vehicle v) {
        vehicles.remove(v);
        System.out.println(v + " удален из гаража.");
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }
}