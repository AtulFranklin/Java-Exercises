interface Repairable{
    double repairCost();
    void describe();
}

interface Insurable{
    double insuranceFee();
}

class PocketWatch implements Repairable{
    private String maker;
    private int brokenParts;
    public PocketWatch(String maker, int brokenParts){
        this.maker = maker;
        this.brokenParts = brokenParts;
    }
    public double repairCost(){
        return 15 * brokenParts;
    }
    public void describe(){
        System.out.println("Pocket watch by " + maker + " - "+ brokenParts + " broken parts");
    }
}

class GrandfatherClock implements Repairable, Insurable{
    private String maker;
    private int brokenParts;
    public GrandfatherClock(String maker, int brokenParts){
        this.maker = maker;
        this.brokenParts = brokenParts;
    }
    public double repairCost(){
        return 40 + 20 * brokenParts;
    }
    public double insuranceFee(){
        return 0.1 * repairCost();
    }
    public void describe(){
        System.out.println("Grandfather clock by " + maker + " - "+ brokenParts + " broken parts");
    }
}

public class ClockShopMain{
    public static void main(String[] args){
        PocketWatch p1 = new PocketWatch("Elgin", 2);
        GrandfatherClock g1 = new GrandfatherClock("Howard Miller", 3);
        GrandfatherClock g2 = new GrandfatherClock("Ridgeway", 1);
        PocketWatch p2 = new PocketWatch("Waltham", 5);
        Repairable[] items = {p1,g1,p2,g2};
        double totalrepaircost = 0;
        double totalinsurance = 0;
        for(Repairable item : items){
            item.describe();
            double cost = item.repairCost();
            System.out.println("Cost: " + cost);
            if(cost > 70){
                System.out.println("  ** Big job **");
            }
            totalrepaircost += cost;
        }
        Insurable[] clocks = {g1,g2};
        for(Insurable clock : clocks){
            double cost2 = clock.insuranceFee();
            totalinsurance += cost2;
        }
        double grandtotal = totalinsurance + totalrepaircost;
        System.out.println("Total repairs: " + totalrepaircost);
        System.out.println("Total insurance: " + totalinsurance);
        System.out.println("Grand total: " + grandtotal);
    }
}