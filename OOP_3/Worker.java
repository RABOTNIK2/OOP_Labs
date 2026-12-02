public abstract class Worker {
    private final String id;
    private final String name;
    private double coordX;
    private double coordY;
    private boolean isWorking;
    private double shiftHours;
    private double earnings;
    protected static final double HOURLY_RATE = 300.0;

    public Worker(String id, String name, double coordX, double coordY) {
        this.id = id;
        this.name = name;
        this.coordX = coordX;
        this.coordY = coordY;
        this.isWorking = false;
        this.shiftHours = 0;
        this.earnings = 0;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getCoordX() { return coordX; }
    public double getCoordY() { return coordY; }
    public boolean isWorking() { return isWorking; }
    public double getEarnings() { return earnings; }

    public void setCoordinates(double x, double y) {
        this.coordX = x;
        this.coordY = y;
    }

    public void startShift(double hours) {
        this.shiftHours = hours;
        this.isWorking = true;
        System.out.println(getRole() + " " + name + " начинает смену на " + hours + " ч.");
    }

    public void endShift() {
        if (isWorking) {
            earnings += shiftHours * HOURLY_RATE;
            System.out.println(getRole() + " " + name + " завершает смену. Заработок: " + (shiftHours * HOURLY_RATE) + " руб.");
            isWorking = false;
            shiftHours = 0;
        }
    }

    public abstract String getRole();

    protected double getShiftHours() { return shiftHours; }
    protected double getHourlyRate() { return HOURLY_RATE; }
    protected void addEarnings(double amount) { this.earnings += amount; }
    protected void setWorking(boolean working) { this.isWorking = working; }
    protected void resetShift() { this.shiftHours = 0; }
}