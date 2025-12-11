package modell;

public class MertaniHenger {
    private static int hengerDarab = 0;
    private double sugar;
    private double magassag;

    public MertaniHenger(double sugar, double magassag) {
        this.sugar = sugar;
        this.magassag = magassag;
        hengerDarab++;
    }

    public static int getHengerDarab() {
        return hengerDarab;
    }

    public double getSugar() {
        return sugar;
    }

    public double getMagassag() {
        return magassag;
    }

    public double terfogat(){
        return this.sugar*this.sugar*Math.PI*this.magassag;
    }

    @Override
    public String toString() {
        return "Henger{" +
                "sugar=" + sugar +
                ", magassag=" + magassag +
                '}';
    }
}
