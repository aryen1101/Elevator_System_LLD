package components;


public class WeightSensor {

    private final double maxWeight;
    private double currWeight = 0;

    public WeightSensor(double maxWeight) {
        this.maxWeight = maxWeight;
    }

    public double getCurrentWeight() {
        return this.currWeight;
    }

    public void updateWeight(double weight){
        this.currWeight += weight;

        if(this.currWeight < 0){
            this.currWeight = 0;
        }
    }

    public boolean isOverweight(){
        return this.currWeight > this.maxWeight;
    }

}
