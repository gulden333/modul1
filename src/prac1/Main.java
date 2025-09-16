package prac1;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Создаем транспортные средства
        Car car1 = new Car("Toyota", "Camry", 2020, 4, "Automatic");
        Car car2 = new Car("BMW", "X5", 2021, 5, "Manual");
        Motorcycle moto1 = new Motorcycle("Harley-Davidson", "Street 750", 2019, "Cruiser", false);
        Motorcycle moto2 = new Motorcycle("Yamaha", "R1", 2022, "Sport", false);

        // Создаем гаражи
        Garage garage1 = new Garage();
        Garage garage2 = new Garage();

        // Добавляем транспорт в гаражи
        garage1.addVehicle(car1);
        garage1.addVehicle(moto1);
        garage2.addVehicle(car2);
        garage2.addVehicle(moto2);

        // Создаем автопарк
        Fleet fleet = new Fleet();
        fleet.addGarage(garage1);
        fleet.addGarage(garage2);

        // Тестируем запуск и остановку двигателей
        car1.startEngine();
        moto1.startEngine();
        car1.stopEngine();
        moto1.stopEngine();

        // Поиск транспорта
        fleet.findVehicle("BMW");

        // Удаление
        garage1.removeVehicle(moto1);
        fleet.removeGarage(garage2);
    }
}
