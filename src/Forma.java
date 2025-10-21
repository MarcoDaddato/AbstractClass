public abstract class Forma {
    private double base;
    private double altezza;

    public Forma(double base, double altezza){
        setBase(base);
        setAltezza(altezza);
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltezza() {
        return altezza;
    }

    public void setAltezza(double altezza) {
        this.altezza = altezza;
    }

    public abstract void calcolaArea();
}