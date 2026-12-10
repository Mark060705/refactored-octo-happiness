package idlebs;
public class Model {    
    private double point = 0;
    private double pointStat = 0;
    private double pps = 1;
    private int pointGetters = 0;
    private double cost = 1;
    private double getterPower = 1;
    private double getterPowerCost = 10;
    private double getterPowerPower = 1;
    private double getterPowerPowerCost = 100;
    public void pointsAdd() {
        point += pps;
        pointStat += pps;
    }
    public double getPoint() {
        return point;
    }
    public double getPointStat() {
        return pointStat;
    }
    public double getPps() {
        return pps;
    }
    public int getPointGetters() {
        return pointGetters;
    }
    public double getCost() {
        return cost;
    }
    public double getGetterPower() {
        return getterPower;
    }
    public double getGetterPowerCost() {
        return getterPowerCost;
    }
    public double getGetterPowerPower() {
        return getterPowerPower;
    }

    public double getGetterPowerPowerCost() {
        return getterPowerPowerCost;
    }
    private void ppsClac(){
        pps = (pointGetters * (getterPower * (getterPowerPower / 20) )) + 1;
    }
    private void costsCalc(){
        cost = 1 * (Math.pow(1.1, pointGetters));
        getterPowerCost = 10 * (Math.pow(1.5, (getterPower - 1)));
        getterPowerPowerCost = 100 * (Math.pow(2, (getterPowerPower - 1)));
    }
    public void powerIncrease(){
        if (point > getterPowerCost){
            point -= getterPowerCost;
            getterPower++;
            ppsClac();
            costsCalc();
        }
    }
    public void increaseBuyers() {
        if (point > cost){
            point -= cost;
            pointGetters++;
            ppsClac();
            costsCalc();
        }
    }
    public void powerPowerIncrease(){
        if (point > getterPowerPowerCost){
            if (getterPowerPower < 20){
                point -= getterPowerPowerCost;
                getterPowerPower++;
                ppsClac();
                costsCalc();
            }
        }
    }
    @Deprecated
    public void reset(){
        point = 0;
        pointStat = 0;
        pps = 1;
        pointGetters = 0;
        cost = 1;
        getterPower = 1;
        getterPowerCost = 10;
        getterPowerPower = 1;
        getterPowerPowerCost = 100;
    }
    public void init(double point, double pointStat, int pointGetters, double getterPower, double getterPowerPower) {
        this.point = point;
        this.pointStat = pointStat;
        this.pointGetters = pointGetters;
        this.getterPower = getterPower;
        this.getterPowerPower = getterPowerPower;
        ppsClac();
        costsCalc();
    }            
    
}