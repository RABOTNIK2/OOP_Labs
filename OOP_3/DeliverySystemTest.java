import java.util.List;

public class DeliverySystemTest {
    public static void main(String[] args) {
        System.out.println("=== Тестирование системы доставки ===\n");

        Product p1 = new Product("P001", "Молоко", 80.0);
        assert p1.getId().equals("P001");
        assert p1.getPrice() == 80.0;
        System.out.println("✓ Тест 1: Товар");

        User u1 = new User("U001", "Тест", 70.0, 70.0);
        assert u1.getId().equals("U001");
        assert u1.distanceTo(50.0, 50.0) > 0;
        System.out.println("✓ Тест 2: Пользователь");

        Warehouse wh = new Warehouse("WH-001", 50.0, 50.0, 9, 21);
        assert wh.getId().equals("WH-001");
        assert !wh.isOpen();
        System.out.println("✓ Тест 3: Склад");

        Supplier sup = new Supplier("SUP-001", "Поставщик");
        wh.addSupplier(sup);
        wh.orderFromSupplier(sup, p1, 10);
        assert wh.checkAvailability(p1);
        assert wh.getStockQuantity(p1) == 10;
        System.out.println("✓ Тест 4: Пополнение");

        Picker picker = new Picker("W001", "Сборщик", 50.0, 50.0);
        assert picker.getRole().equals("Сборщик");
        picker.startShift(8.0);
        assert picker.isWorking();
        System.out.println("✓ Тест 5: Работник");

        Order order = new Order("ORD-001", u1, List.of(p1));
        assert order.getStatus().equals("Создан");
        assert order.getRequestedItems().size() == 1;
        System.out.println("✓ Тест 6: Заказ");

        wh.addWorker(picker);
        Courier courier = new Courier("C001", "Курьер", 50.0, 50.0);
        courier.startShift(8.0);
        wh.addWorker(courier);
        wh.openWarehouse(10);
        wh.processOrder(order);
        assert order.getStatus().equals("Доставляется");
        assert order.getAssignedPicker() != null;
        assert order.getAssignedCourier() != null;
        System.out.println("✓ Тест 7: Обработка");

        picker.endShift();
        courier.endShift();
        assert picker.getEarnings() == 2400.0;
        assert courier.getEarnings() == 2400.0;
        System.out.println("✓ Тест 8: Завершение смены");

        Warehouse wh2 = new Warehouse("WH-002", 20.0, 20.0, 9, 18);
        assert wh2.isWorkingAt(10);
        assert !wh2.isWorkingAt(20);
        System.out.println("✓ Тест 9: Время работы склада");

        long time = wh.estimateDeliveryTime(u1, 3);
        assert time > 0;
        System.out.println("✓ Тест 10: Оценка времени доставки (" + time + " сек)");

        System.out.println("\n=== Все тесты пройдены ===");
    }
}