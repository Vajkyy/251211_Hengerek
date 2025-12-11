package model;

public class Henger {
    private static int hengerDarab = 0;
    private double sugar, magassag;

    public Henger(double r, double m) {
       this.sugar = r;
        this.magassag = m;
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
        return 0;
    }

    @Override
    public String toString() {
        return "Henger{" +
                "hengerDarab=" + hengerDarab +
                ", sugar=" + sugar +
                ", magassag=" + magassag +
                '}';
    }
}
