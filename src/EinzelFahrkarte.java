public class  EinzelFahrkarte extends Fahrkarte {


    public EinzelFahrkarte(double preis) {
        super(preis);
    }

    public EinzelFahrkarte(int preisstufe) {
        super(preisstufen[preisstufe-1]);
    }
}
