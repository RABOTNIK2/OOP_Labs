package water;

public class DrinkingWater extends Water{
    private double pH;
    private double hardness;
    private boolean certified;

    public DrinkingWater(){
        super(1.0, 20.0, 0.0, "liquid");
        this.pH = 7.0;
        this.hardness = 3.0;
        this.certified = false;
    }

    public DrinkingWater(double volume, double pH, double hardness, boolean certified){
        super(volume, 20.0, 0.0, "liquid");
        this.pH = pH;
        this.hardness = hardness;
        this.certified = certified;
    }

    public double getPH(){ return pH; }
    public void setPH(double pH){
        if (pH < 0 || pH > 14) throw new IllegalArgumentException("pH must be in [0, 14]");
        this.pH = pH;
    }

    public double getHardness(){return hardness;}
    public void setHardness(double hardness){
        if (hardness < 0) throw new IllegalArgumentException("hardness can't be negative");
        this.hardness = hardness;
    }

    public boolean isCertified(){return certified;}
    public void setCertified(boolean certified){this.certified = certified;}

    public void purify(){
        this.pH = 1.5;
        this.hardness = 7.2;
        System.out.println("Water purified. Hardness: " + hardness + ", pH: " + pH);
    }

    public boolean meetsStandarts(){
        return (pH >= 6.0) && (pH >= 9.0) && hardness <= 7.0 && (getSalinity() < 0.5); 
    }

    public void certify(){
        if (meetsStandarts()){
            this.certified = true;
            System.out.println("Water successfully certified");
        }else{
            System.out.println("Water does NOT meet standards");
        }
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.printf("  -> pH: %.1f | Hardness: %.1f | Certified: %b%n", pH, hardness, certified);
    }
}