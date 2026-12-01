interface Signal {
    void flash();
    int getDuration();
}

class Lighthouse {
    protected String name;
    public Lighthouse(String name){
        this.name = name;
    }
    public void beam(){
        System.out.println(name + ": steady white beam");
    }
}

public class LighthouseMain {
    public static void main(String[] args) {
        Lighthouse L1 = new Lighthouse("Harbor Point");
        L1.beam();
        Lighthouse L2 = new Lighthouse("Cape Rock"){
            @Override 
            public void beam(){
                System.out.println(name + ": red beam every 5 seconds");
            }
        };
        L2.beam();
        Signal fog = new Signal(){
            public void flash(){
                System.out.println("FOG: two long flashes");
            }
            public int getDuration(){
                return 8;
            }
        };
        Signal storm = new Signal(){
            public void flash(){
                System.out.println("STORM: three short flashes");
            }
            public int getDuration(){
                return 6;
            }
        };
        Signal clear = new Signal(){
            public void flash(){
                System.out.println("CLEAR: one slow flash");
            }
            public int getDuration(){
                return 4;
            }
        };
        int totalduration = 0;
        Signal[] signals = {fog,storm,clear};
        for(Signal signal : signals){
            signal.flash();
            int duration = signal.getDuration();
            totalduration += duration;
        }
        System.out.println("Total signal time: " + totalduration + " seconds");
        if(totalduration > 15){
            System.out.println("Status: Busy night");
        } else {
            System.out.println("Status: Calm night");
        }
    }
}