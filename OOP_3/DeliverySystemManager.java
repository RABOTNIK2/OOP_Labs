import java.util.*;

public class DeliverySystemManager {
    private final List<Warehouse> warehouses;
    private final Map<String, User> users;

    public DeliverySystemManager() {
        this.warehouses = new ArrayList<>();
        this.users = new HashMap<>();
    }

    public void addWarehouse(Warehouse warehouse) { warehouses.add(warehouse); }

    public void registerUser(User user) { users.put(user.getId(), user); }

    public Warehouse findBestWarehouse(User user, List<Product> products) {
        Warehouse best = null;
        long minTime = Long.MAX_VALUE;

        for (Warehouse w : warehouses) {
            if (!w.isOpen()) continue;

            boolean allAvailable = products.stream().allMatch(w::checkAvailability);

            if (allAvailable) {
                long time = w.estimateDeliveryTime(user, products.size());
                if (time < minTime) {
                    minTime = time;
                    best = w;
                }
            }
        }
        return best;
    }

    public Order createOrder(String orderId, User user, List<Product> products, boolean askIfUnavailable) {
        Warehouse warehouse = findBestWarehouse(user, products);

        if (warehouse == null) {
            System.out.println("Нет доступных складов для заказа " + orderId);
            return null;
        }

        Order order = new Order(orderId, user, products);

        List<Product> unavailable = new ArrayList<>();
        for (Product p : products) {
            if (!warehouse.checkAvailability(p)) {
                unavailable.add(p);
            }
        }

        if (!unavailable.isEmpty() && askIfUnavailable) {
            System.out.println("Недоступные товары: " + unavailable);
            System.out.println("Пользователь отказывается от заказа.");
            order.setStatus("Отменен пользователем");
            return order;
        }

        warehouse.processOrder(order);
        return order;
    }

    public void printAllWarehouses() {
        for (Warehouse w : warehouses) {
            w.printStatus();
        }
    }
}