package model;

public class LyukasHenger extends TomorHenger {
    private double falvastagsag;


    public LyukasHenger(double r, double m, double fajsuly, double falvastagsag) {
        super(r, m, fajsuly);
        this.falvastagsag = falvastagsag;
    }

    public LyukasHenger(double r, double m, double falvastagsag) {
        super(r, m);
        this.falvastagsag = falvastagsag;
    }

    public double getFalvastagsag() {
        return falvastagsag;
    }

    public double terfogat() {
        return super.terfogat() * getFajsuly();
    }

    @Override
    public String toString() {
        return "Cso{" +
                "falvastagsag=" + falvastagsag +
                '}';
    }
}
