import java.util.Random;

public class Courier extends Worker {
    private static final int SECONDS_PER_UNIT = 30;
    private static final int WAREHOUSE_EXIT_TIME = 60;
    private static final int DELIVERY_TIME = 60;
    private static final double NO_SHOW_PROBABILITY = 0.1;
    private static final double PENALTY_AMOUNT = 500.0;

    private boolean isAvailable;
    private double penalty;
    private boolean didShowUp;

    public Courier(String id, String name, double coordX, double coordY) {
        super(id, name, coordX, coordY);
        this.isAvailable = true;
        this.penalty = 0.0;
        this.didShowUp = true;
    }

    @Override
    public String getRole() {
        return "Курьер";
    }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }
    public double getPenalty() { return penalty; }
    public boolean didShowUp() { return didShowUp; }

    public boolean willShowUp() {
        Random random = new Random();
        double roll = random.nextDouble();
        didShowUp = roll > NO_SHOW_PROBABILITY;

        if (!didShowUp) {
            penalty += PENALTY_AMOUNT;
            System.out.println("[ВНИМАНИЕ] Курьер " + getName() + " не явился на смену! Отрезали яйцо и штраф: " + PENALTY_AMOUNT + " руб.");
        } else {
            System.out.println("Курьер " + getName() + " явился на смену.");
        }
        return didShowUp;
    }

    public long calculateDeliveryTime(double distance) {
        return (long)(distance * SECONDS_PER_UNIT) + WAREHOUSE_EXIT_TIME + DELIVERY_TIME;
    }

    public long calculateReturnTime(double distance) {
        return (long)(distance * SECONDS_PER_UNIT);
    }

    public void deliverOrder(Order order, User user, double warehouseX, double warehouseY) {
        double distance = user.distanceTo(warehouseX, warehouseY);
        long deliveryTime = calculateDeliveryTime(distance);
        long returnTime = calculateReturnTime(distance);

        System.out.println("Курьер " + getName() + " доставляет заказ " + order.getId() + " пользователю " + user.getName());
        System.out.println("  Расстояние: " + String.format("%.2f", distance) + " у.е.");
        System.out.println("  Время доставки: " + deliveryTime + " сек (" + (deliveryTime / 60) + " мин " + (deliveryTime % 60) + " сек)");
        System.out.println("  Время возврата: " + returnTime + " сек (" + (returnTime / 60) + " мин " + (returnTime % 60) + " сек)");

        isAvailable = false;
    }

    public void returnToWarehouse(double warehouseX, double warehouseY) {
        setCoordinates(warehouseX, warehouseY);
        isAvailable = true;
        System.out.println("Курьер " + getName() + " вернулся на склад.");
    }

    @Override
    public void startShift(double hours) {
        if (!willShowUp()) {
            System.out.println("Курьер " + getName() + " не может начать смену — не явился.");
            return;
        }
        super.startShift(hours);
    }

    @Override
    public void endShift() {
        if (isWorking()) {
            double earned = getShiftHours() * getHourlyRate();
            double finalPay = earned - penalty;

            System.out.println("Курьер " + getName() + " завершает смену.");
            System.out.println("  Начислено: " + earned + " руб.");
            if (penalty > 0) {
                System.out.println("  Штраф: " + penalty + " руб.");
                System.out.println("  К выплате: " + finalPay + " руб.");
            }

            addEarnings(finalPay);
            setWorking(false);
            resetShift();
            penalty = 0.0;
        }
    }
}