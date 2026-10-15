package water;

public class Water extends NaturalResources{
    private double temperature;
    private double salinity;
    private String state;

    public Water(){
        super("Water", 0.0, true);
        this.temperature = 0.0;
        this.salinity = 0.0;
        this.state = "liquid";
    }

    public Water(double volume, double temperature, double salinity, String state){
        super("Water", volume, true);
        this.temperature = temperature;
        this.salinity = salinity;
        this.state = state;
    }

    public double getTemperature(){return temperature;}
    public void setTemperature(double temperature){this.temperature = temperature;}

    public double getSalinity(){return salinity;}
    public void setSalinity(double salinity){
        if (salinity < 0) throw new IllegalArgumentException("Salinity can't be negative");
        this.salinity = salinity;
    }

    public String getState(){return state;}
    public void setState(String state){this.state = state;}

    public void updateStatus(){
        if (temperature < 0 ) this.state = "solid";
        else if (temperature > 100) this.state = "gas";
        else this.state = "liquid";
    }

    public void heat(double delta){
        this.temperature += delta;
        updateStatus();
        System.out.printf("Water heated to " + temperature + "C");
    }

    public boolean isSuitableForLive(){
        return (salinity < 1.0) && (temperature > 0) && (temperature < 100);
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.printf("  -> Temperature: %.1f°C | Salinity: %.2f | State: %s%n", temperature, salinity, state);
    }
}