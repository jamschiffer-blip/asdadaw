public class  EinzelFahrkarte extends Fahrkarte {


    public EinzelFahrkarte(double preis) {
        super(preis);
    }

    public EinzelFahrkarte(int preisstufe) {
        super(preisstufen[preisstufe-1]);
    }

    @Override
    public String toString() {
        return super.toString() + "Fahrkarte ist entwertet!";
    }
    public boolean nutzen(){
        if(isGueltig()== true) return true;
        return false;
    }
}
