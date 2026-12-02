public class Picker extends Worker {
    private static final int SECONDS_PER_ITEM = 45;

    public Picker(String id, String name, double coordX, double coordY) {
        super(id, name, coordX, coordY);
    }

    @Override
    public String getRole() {
        return "Сборщик";
    }

    public long calculatePickingTime(int itemCount) {
        return itemCount * SECONDS_PER_ITEM;
    }

    public void pickOrder(Order order) {
        long time = calculatePickingTime(order.getAvailableItems().size());
        System.out.println("Сборщик " + getName() + " собирает заказ " + order.getId() + " (" + order.getAvailableItems().size() + " товаров, " + time + " сек = " + (time / 60) + " мин " + (time % 60) + " сек)");
    }
}