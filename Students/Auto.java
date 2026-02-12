public class Auto {  
    private String marke;
    private int kilometer;
    private boolean automatik;
    private double tankFuellstand; // Liter Benzin in Tank

    //Konstruktor
    public Auto(){
        setMarke("Mazda");
        setKilometer(100);
        setAutomatik(true);
        this.tankFuellstand = 10.0;
    }

    public Auto(String marke, int kilometer, boolean automatik){
        setMarke(marke);
        setKilometer(kilometer);
        setAutomatik(automatik);
    }

    // get-set Methoden
    public String getMarke(){
        return this.marke;
    }

    public void setMarke(String marke){
        if (marke != null) {
            this.marke = marke; 
        } else {
            System.out.println("Error : Answer not possible"); 
        }

    }

    public int getKilometer(){
        return this.kilometer;
    }

    public void setKilometer(int kilometer){
        if (kilometer >= 0) {
            this.kilometer = kilometer;
        } else {
            System.out.println("Error : Answer not possible");
        }
    } 

    public boolean hasAutomatik(){
        return this.automatik;
    }

    public void setAutomatik(boolean automatik){
        this.automatik = automatik;
    }

    public double getTankFuellstand(){
        return this.tankFuellstand;
    }

    // Verschiedene Methode für dieses Objekt;

    public double tanken(double liter){
        if (liter > 0.0) {
            if (liter < 50.0 - this.tankFuellstand) {
                this.tankFuellstand += liter;  // equivalent this.tankFuellstand = this.tankFuellstand + liter
                return liter;
            } else  {
                double getankt = 50.0 - this.tankFuellstand;
                this.tankFuellstand  = 50.0;
                return getankt;
            }

        } else {
            System.out.println("FEHLER : negativer Wert für getankte Liter");
            return -1.0;
        }

    }

    public boolean fahren(){
        if (this.tankFuellstand > 1.0) {
            this.tankFuellstand -= 1.0;
            return true;
        } else {
            return false;
        }
    }

    public String toString(){
        String str = "";
        if (automatik) {
            str += "Auto: " + marke + ", Km : " + kilometer + ", " + "Automatik";
        }
        else {
            str += "Auto: " + marke + ", Km : " + kilometer + ", " + "Handschaltung";
        }
        return str;
    }
    // Print Methode

    public void printAuto(){
        //System.out.println(this.toString());
        System.out.println(this);
    }

}