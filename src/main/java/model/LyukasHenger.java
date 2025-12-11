package model;

public class Cso extends TomorHenger {
    private double falvastagsag;


    public Cso(double r, double m, double fajsuly) {
        super(r, m, fajsuly);
    }

    public Cso(double r, double m) {
        super(r, m);
    }

    public double getFalvastagsag() {
        return falvastagsag;
    }

    public double terfogat() {
        return super.terfogat();
    }

    @Override
    public String toString() {
        return "Cso{" +
                "falvastagsag=" + falvastagsag +
                '}';
    }
}
