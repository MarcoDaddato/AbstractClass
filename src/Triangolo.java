public class Triangolo extends Forma{
    public Triangolo(double base, double altezza){
        super(base, altezza);
    }

    @Override
    public void calcolaArea() {
        System.out.println("L'area del triangolo è: " + getBase()*getAltezza()/2);
    }
}
