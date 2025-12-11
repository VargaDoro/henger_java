package modell;

public class LyukasMertaniHenger extends TomorHenger {
    private double vastagsag;

    public LyukasMertaniHenger(double sugar, double magassag, double fajsuly, double vastagsag) {
        super(sugar, magassag, fajsuly);
        this.vastagsag = vastagsag;
    }

    public LyukasMertaniHenger(double sugar, double magassag, double vastagsag) {
        this(sugar, magassag, 1, vastagsag);
    }

    public double getVastagsag() {
        return vastagsag;
    }

    @Override
    public double terfogat() {
        MertaniHenger belso = new MertaniHenger(this.getSugar()-this.vastagsag, this.getMagassag());
        return super.terfogat()-belso.terfogat();
    }

    @Override
    public String toString() {
        return "Cso{" +
                "sugar= " + getSugar() +
                "magassag= " + getMagassag() +
                "fajsuly= " + getFajsuly() +
                "vastagsag=" + vastagsag +
                '}';
    }
}
