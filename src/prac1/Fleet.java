package prac1;
import java.util.ArrayList;
import java.util.List;

class Fleet {
    private List<Garage> garages = new ArrayList<>();

    public void addGarage(Garage g) {
        garages.add(g);
        System.out.println("Гараж добавлен в автопарк.");
    }

    public void removeGarage(Garage g) {
        garages.remove(g);
        System.out.println("Гараж удален из автопарка.");
    }

    public List<Garage> getGarages() {
        return garages;
    }

    // Поиск транспорта по марке
    public void findVehicle(String brand) {
        System.out.println("Поиск транспортных средств марки " + brand + ":");
        for (Garage g : garages) {
            for (Vehicle v : g.getVehicles()) {
                if (v.brand.equalsIgnoreCase(brand)) {
                    System.out.println("  Найдено: " + v);
                }
            }
        }
    }
}