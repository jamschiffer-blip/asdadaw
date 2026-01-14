public abstract class Fahrkarte {
    private double preis;
    private boolean gueltig ;
    protected static double[] preisstufen = {1.8,2.9,3.8,5.6};

    public Fahrkarte(double preis) {
        this.preis = preis;
        this.gueltig = true;
    }
    protected void entwerten(){
        gueltig = false;
    }

    public double getPreis() {
        return preis;
    }

    public boolean isGueltig() {
        return gueltig;
    }
    public String toString(){
        return "Fahrpreis" + preis + " Euro";
    }
    public abstract boolean nutzen();


}
