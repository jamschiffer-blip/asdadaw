public class Mehrfahrtenkarte extends Fahrkarte implements Rueckfahrt
{
    private int AnzahlFahrten;
    public Mehrfahrtenkarte(double preis,int AnzahlFahrten)
    {
        super(preis);
        this.AnzahlFahrten = AnzahlFahrten;
    }

    @Override
    public String toString() {
        return super.toString() + "Anzahl verbleibende Fahrten: " + AnzahlFahrten;
    }

    @Override
    public boolean nutzen() {
        if(AnzahlFahrten>=1){
            AnzahlFahrten = AnzahlFahrten -1;
            return true;
        }
        return false;
    }

    @Override
    public boolean nutzen(boolean Rueckfahrt) {
        if(AnzahlFahrten>=2){
            nutzen();
            nutzen();
            return true;
        }
        return false;
    }
}
