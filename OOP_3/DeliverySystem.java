import java.util.List;

public class DeliverySystem {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация системы доставки (Задание 2) ===\n");

        Warehouse wh1 = new Warehouse("WH-001", 50.0, 50.0, 9, 21);
        Warehouse wh2 = new Warehouse("WH-002", 20.0, 30.0, 10, 22);

        Supplier supplier = new Supplier("SUP-001", "Поставщик №1");
        wh1.addSupplier(supplier);
        wh2.addSupplier(supplier);

        Product milk = new Product("P001", "Молоко", 80.0);
        Product bread = new Product("P002", "Хлеб", 50.0);
        Product apples = new Product("P003", "Яблоки", 120.0);

        wh1.orderFromSupplier(supplier, milk, 10);
        wh1.orderFromSupplier(supplier, bread, 5);
        wh1.orderFromSupplier(supplier, apples, 8);

        wh2.orderFromSupplier(supplier, milk, 3);

        Picker picker1 = new Picker("W001", "Иван Сборщиков", 50.0, 50.0);
        Picker picker2 = new Picker("W002", "Мария Сборщикова", 20.0, 30.0);
        Courier courier1 = new Courier("C001", "Петр Курьеров", 50.0, 50.0);
        Courier courier2 = new Courier("C002", "Анна Курьерова", 20.0, 30.0);

        wh1.addWorker(picker1);
        wh1.addWorker(courier1);
        wh2.addWorker(picker2);
        wh2.addWorker(courier2);

        wh1.openWarehouse(10);
        wh2.openWarehouse(10);

        picker1.startShift(8.0);
        picker2.startShift(6.0);
        courier1.startShift(8.0);
        courier2.startShift(6.0);

        User user1 = new User("U001", "Алексей", 70.0, 70.0);

        DeliverySystemManager manager = new DeliverySystemManager();
        manager.addWarehouse(wh1);
        manager.addWarehouse(wh2);
        manager.registerUser(user1);

        Order order1 = manager.createOrder("ORD-001", user1, List.of(milk, bread, apples), true);

        if (order1 != null) {
            System.out.println("\nСтатус: " + order1.getStatus());
            System.out.println("Доступные: " + order1.getAvailableItems());
            System.out.println("Итого: " + order1.getTotalPrice() + " руб.");
        }

        wh1.workerReturnToWarehouse(courier1);

        wh1.closeWarehouse();
        Order order2 = new Order("ORD-002", user1, List.of(milk));
        wh1.processOrder(order2);
        System.out.println("Статус ORD-002: " + order2.getStatus());

        picker1.endShift();
        picker2.endShift();
        courier1.endShift();
        courier2.endShift();

        System.out.println("\n=== Демонстрация завершена ===");
    }
}