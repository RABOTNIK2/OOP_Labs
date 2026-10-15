package water;

public class NaturalResources{
    private String name;
    private double volume;
    private boolean renewable;

    // Конструкторы
    public NaturalResources(){
        this.name = "Unknown";
        this.volume = 0.0;
        this.renewable = false;
    }

    public NaturalResources(String name, double volume, boolean renewable){
        this.name = name;
        this.volume = volume;
        this.renewable = renewable;
    }

    // Геттеры и сетторы
    public String getName(){return name;}
    public void setName(String name){this.name = name;}

    public double getVolume(){return volume;}
    public void setVolume(double volume){
        if (volume < 0 ) throw new IllegalArgumentException("Volume can't be negative");
        this.volume = volume;
    }

    public boolean isRenewable(){return renewable;}
    public void setRenewable(boolean renewable){this.renewable = renewable;}
    
    public void extractResources(){
        System.out.println("Extracting resource: " +name);
    }

    public double calc(){
        return volume* (renewable ? 1.5: 1.0);
    }

    public void printInfo(){
        System.out.printf("Resource: %s | Volume: %.2f | Renewable: %b%n", name, volume, renewable);
    }

    @Override
    public String toString(){
        return "NaturalResource{" + name + ", " + volume + ", " + renewable + "}";
    }

}