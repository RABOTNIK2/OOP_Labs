import java.util.*;

public class Warehouse {
    private final String id;
    private final Map<String, Integer> stock;
    private final List<Picker> pickers;
    private final List<Courier> couriers;
    private final List<Supplier> suppliers;
    private final List<Order> pendingOrders;
    private final double coordX;
    private final double coordY;
    private final int openHour;
    private final int closeHour;
    private boolean isOpen;

    public Warehouse(String id, double coordX, double coordY, int openHour, int closeHour) {
        this.id = id;
        this.coordX = coordX;
        this.coordY = coordY;
        this.openHour = openHour;
        this.closeHour = closeHour;
        this.stock = new HashMap<>();
        this.pickers = new ArrayList<>();
        this.couriers = new ArrayList<>();
        this.suppliers = new ArrayList<>();
        this.pendingOrders = new ArrayList<>();
        this.isOpen = false;
    }

    public String getId() { return id; }
    public double getCoordX() { return coordX; }
    public double getCoordY() { return coordY; }
    public Map<String, Integer> getStock() { return stock; }
    public int getOpenHour() { return openHour; }
    public int getCloseHour() { return closeHour; }
    public boolean isOpen() { return isOpen; }
    public List<Order> getPendingOrders() { return pendingOrders; }

    public void openWarehouse(int currentHour) {
        if (currentHour >= openHour && currentHour < closeHour) {
            isOpen = true;
            System.out.println("Склад " + id + " открыт (график: " + openHour + ":00 — " + closeHour + ":00)");
            if (!pendingOrders.isEmpty()) {
                System.out.println("Обработка " + pendingOrders.size() + " накопленных заказов...");
                processPendingOrders();
            }
        } else {
            System.out.println("Склад " + id + " не может быть открыт в " + currentHour + ":00 (график: " + openHour + ":00 — " + closeHour + ":00)");
        }
    }

    public void closeWarehouse() {
        isOpen = false;
        System.out.println("Склад " + id + " закрыт до " + openHour + ":00");
    }

    public boolean isWorkingAt(int hour) {
        return hour >= openHour && hour < closeHour;
    }

    public void addSupplier(Supplier supplier) { suppliers.add(supplier); }

    public void orderFromSupplier(Supplier supplier, Product product, int quantity) {
        System.out.println("Склад " + id + " заказывает " + quantity + " ед. " + product.getName() + " у " + supplier.getName());
        supplier.deliverProducts(this, List.of(product), quantity);
    }

    public void receiveProducts(List<Product> products, int quantity) {
        for (Product product : products) {
            stock.merge(product.getId(), quantity, Integer::sum);
        }
        System.out.println("Склад " + id + " принял товары. Склад: " + stock);
    }

    public void addWorker(Worker worker) {
        if (worker instanceof Picker) {
            pickers.add((Picker) worker);
        } else if (worker instanceof Courier) {
            couriers.add((Courier) worker);
        }
    }

    public List<Picker> getPickers() { return pickers; }
    public List<Courier> getCouriers() { return couriers; }

    public boolean checkAvailability(Product product) {
        return stock.getOrDefault(product.getId(), 0) > 0;
    }

    public int getStockQuantity(Product product) {
        return stock.getOrDefault(product.getId(), 0);
    }

    public void processOrder(Order order) {
        if (!isOpen) {
            System.out.println("Склад " + id + " закрыт. Заказ " + order.getId() + " добавлен в очередь.");
            pendingOrders.add(order);
            order.setStatus("Ожидает открытия склада");
            return;
        }

        System.out.println("\n=== Обработка заказа " + order.getId() + " на складе " + id + " ===");

        List<Product> unavailable = new ArrayList<>();
        for (Product product : order.getRequestedItems()) {
            if (checkAvailability(product)) {
                order.addAvailableItem(product);
                stock.put(product.getId(), stock.get(product.getId()) - 1);
            } else {
                unavailable.add(product);
                System.out.println("  Товар " + product.getName() + " недоступен");
            }
        }

        if (!unavailable.isEmpty()) {
            order.setUnavailableItems(unavailable);
        }

        if (order.getAvailableItems().isEmpty()) {
            order.setStatus("Отменен (нет товаров)");
            System.out.println("Заказ " + order.getId() + " отменен — нет товаров");
            return;
        }

        Picker availablePicker = pickers.stream().filter(Worker::isWorking).findFirst().orElse(null);

        if (availablePicker == null) {
            order.setStatus("Ожидает сборщика");
            System.out.println("Нет сборщиков — заказ в очереди");
            pendingOrders.add(order);
            return;
        }

        order.assignPicker(availablePicker);
        order.setStatus("Собирается");
        availablePicker.pickOrder(order);

        Courier availableCourier = couriers.stream()
                .filter(Courier::isAvailable)
                .filter(Worker::isWorking)
                .filter(Courier::didShowUp)
                .findFirst()
                .orElse(null);

        if (availableCourier == null) {
            order.setStatus("Ожидает курьера");
            System.out.println("Нет курьеров — заказ в очереди");
            pendingOrders.add(order);
            return;
        }

        order.assignCourier(availableCourier);
        order.setStatus("Доставляется");
        availableCourier.deliverOrder(order, order.getUser(), coordX, coordY);
    }

    public void processPendingOrders() {
        if (pendingOrders.isEmpty()) {
            System.out.println("Очередь заказов пуста.");
            return;
        }

        List<Order> processed = new ArrayList<>();
        for (Order order : pendingOrders) {
            processOrder(order);
            if (!order.getStatus().startsWith("Ожидает")) {
                processed.add(order);
            }
        }
        pendingOrders.removeAll(processed);
        System.out.println("В очереди осталось: " + pendingOrders.size());
    }

    public void workerReturnToWarehouse(Courier courier) {
        courier.returnToWarehouse(coordX, coordY);
    }

    public void printStock() {
        System.out.println("Склад " + id + " — склад: " + stock);
    }

    public void printStatus() {
        System.out.println("\n=== Склад " + id + " ===");
        System.out.println("  Координаты: (" + coordX + ", " + coordY + ")");
        System.out.println("  График: " + openHour + ":00 — " + closeHour + ":00");
        System.out.println("  Статус: " + (isOpen ? "Открыт" : "Закрыт"));
        System.out.println("  Склад: " + stock);
        System.out.println("  Сборщиков: " + pickers.size());
        System.out.println("  Курьеров: " + couriers.size());
        System.out.println("  В очереди: " + pendingOrders.size());
    }

    public long estimateDeliveryTime(User user, int itemCount) {
        double distance = user.distanceTo(coordX, coordY);
        long pickingTime = itemCount * 45L;
        long deliveryTime = (long)(distance * 30) + 60 + 60;
        return pickingTime + deliveryTime;
    }
}