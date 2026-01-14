public class Fahrkarte {
    private double preis;
    private boolean gueltig ;
    protected static double[] preisstufen = {1.8,2.9,3.8,5.6};

    public Fahrkarte(double preis,boolean gueltig) {
        this.preis = preis;
        this.gueltig = gueltig;
        gueltig = true;
    }
    protected void entwerten(){
        gueltig = false;
    }

}
