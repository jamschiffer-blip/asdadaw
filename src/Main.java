//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    GueltigeFahrten g = new GueltigeFahrten() {
        Fahrkarte[] feldneu;
        int index = 0;
        @Override
        public Fahrkarte[] pruefen(Fahrkarte[] feld) {
            for(int i = 0; i <= feld.length; i++)
            {
                if(feld[i].isGueltig()==true){
                    feldneu[index] = feld[i];
                    index++;
                }
            }
            return feldneu;
        }
    };
}
