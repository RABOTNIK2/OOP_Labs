package water;

class Main {
    public static void main(String args[]){
        System.out.println("Natural Resource");
        NaturalResources resource = new NaturalResources("Oil", 1000, false);
        resource.extractResources();
        System.out.println("Reserve: " + resource.calc());
        resource.printInfo();

        System.out.println("\nWater");
        Water water = new Water(500, 25, 0.5, "liquid");
        water.heat(80);
        water.printInfo();
        System.out.println("Suitable for life: " + water.isSuitableForLive());

        System.out.println("\nDrinking Water");
        DrinkingWater drinking = new DrinkingWater(1.5, 7.5, 5.0, false);
        drinking.purify();
        drinking.certify();
        drinking.printInfo();
    }
}