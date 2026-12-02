import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String id;
    private final User user;
    private final List<Product> requestedItems;
    private final List<Product> availableItems;
    private List<Product> unavailableItems;
    private String status;
    private Picker assignedPicker;
    private Courier assignedCourier;

    public Order(String id, User user, List<Product> requestedItems) {
        this.id = id;
        this.user = user;
        this.requestedItems = new ArrayList<>(requestedItems);
        this.availableItems = new ArrayList<>();
        this.unavailableItems = new ArrayList<>();
        this.status = "Создан";
    }

    public String getId() { return id; }
    public User getUser() { return user; }
    public List<Product> getRequestedItems() { return requestedItems; }
    public List<Product> getAvailableItems() { return availableItems; }
    public List<Product> getUnavailableItems() { return unavailableItems; }
    public String getStatus() { return status; }
    public Picker getAssignedPicker() { return assignedPicker; }
    public Courier getAssignedCourier() { return assignedCourier; }

    public void setStatus(String status) { this.status = status; }

    public void addAvailableItem(Product product) {
        availableItems.add(product);
    }

    public void setUnavailableItems(List<Product> items) {
        this.unavailableItems = items;
    }

    public void assignPicker(Picker picker) { this.assignedPicker = picker; }
    public void assignCourier(Courier courier) { this.assignedCourier = courier; }

    public double getTotalPrice() {
        return availableItems.stream().mapToDouble(Product::getPrice).sum();
    }

    @Override
    public String toString() {
        return "Order[" + id + ", статус=" + status + "]";
    }
}