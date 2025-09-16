package lab1;

class Employee {
    protected String name;
    protected int id;
    protected String position;

    public Employee(String name, int id, String position) {
        this.name = name;
        this.id = id;
        this.position = position;
    }

    // Метод для расчета зарплаты (будет переопределяться в подклассах)
    public double calculateSalary() {
        return 0.0;
    }

    public void displayInfo() {
        System.out.println("Имя: " + name);
        System.out.println("ID: " + id);
        System.out.println("Должность: " + position);
        System.out.println("Зарплата: " + calculateSalary());
        System.out.println("----------------------------");
    }
}
