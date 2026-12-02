import java.util.List;

public class Supplier {
    private final String id;
    private final String name;

    public Supplier(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }

    public void deliverProducts(Warehouse warehouse, List<Product> products, int quantity) {
        System.out.println("Поставщик " + name + " привозит " + quantity + " ед. товара на склад " + warehouse.getId());
        warehouse.receiveProducts(products, quantity);
    }
}