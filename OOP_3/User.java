public class User {
    private final String id;
    private final String name;
    private final double coordX;
    private final double coordY;

    public User(String id, String name, double coordX, double coordY) {
        this.id = id;
        this.name = name;
        this.coordX = coordX;
        this.coordY = coordY;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getCoordX() { return coordX; }
    public double getCoordY() { return coordY; }

    public double distanceTo(double x, double y) {
        return Math.sqrt(Math.pow(this.coordX - x, 2) + Math.pow(this.coordY - y, 2));
    }

    @Override
    public String toString() {
        return name + " [" + id + "]";
    }
}