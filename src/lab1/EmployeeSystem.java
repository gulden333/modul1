package lab1;

public class EmployeeSystem {
    public static void main(String[] args) {
        // Создаем разных сотрудников
        Employee worker1 = new Worker("Иван Иванов", 101, 500, 40);
        Employee worker2 = new Worker("Петр Петров", 102, 450, 35);
        Employee manager1 = new Manager("Анна Смирнова", 201, 50000, 10000);
        Employee manager2 = new Manager("Мария Кузнецова", 202, 60000, 15000);

        // Выводим информацию о сотрудниках
        worker1.displayInfo();
        worker2.displayInfo();
        manager1.displayInfo();
        manager2.displayInfo();
    }
}
