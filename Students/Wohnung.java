
public class Wohnung
{
    private String adresse;
    private int groesse;
    private boolean balkon;
    private int anzahlZimmer;
    private double monatsMiete; // Achtung 760.26

    //Konstruktor 2 

    public Wohnung(String adresse, int groesse, boolean balkon, int anzahlZimmer, Double monatsMiete){
        setAdresse(adresse);
        setGroesse(groesse);
        setBalkon(balkon);
        setAnzahlZimmer(anzahlZimmer);
        setMonatsMiete(monatsMiete);
    }

    public Wohnung(){
        setAdresse("Spengergasse");
        setGroesse(100);
        setBalkon(false);
        setAnzahlZimmer(3);
        setMonatsMiete(500.00);
    }

    // get/set methode

    public String getAdresse(){
        return this.adresse;
    }

    public void setAdresse(String adresse){
        if (adresse != null && !adresse.equals("")) {
            this.adresse = adresse; 
        } else {
            System.out.println("Kein richtige adresse geschrieben");
        }

    }

    public int getGroesse(){
        return this.groesse;
    }

    public void setGroesse(int groesse){
        if (groesse >= 30 && groesse<= 150) {
            this.groesse = groesse;
        } else {
            System.out.println("Groesse muss zwichen 30-150 m² sein");
        }
    }

    public boolean hasBalkon(){
        return this.balkon;
    }

    public void setBalkon(boolean balkon){
        this.balkon = balkon;
    }

    public int getAnzahlZimmer(){
        return this.anzahlZimmer;
    }

    public void setAnzahlZimmer(int anzahlZimmer){
        if (anzahlZimmer >= 1 && anzahlZimmer <= 6) {
            this.anzahlZimmer = anzahlZimmer;
        } else {
            System.out.println("Anzahlzimmer muss zwischen 1-6 sein");
        }
    }

    public Double getMonatsMiete(){
        return this.monatsMiete;
    }

    public void setMonatsMiete(Double monatsMiete){
        if (monatsMiete >= 100 && monatsMiete <= 5000) {
            this.monatsMiete = monatsMiete;
        } else {
            System.out.println("Monats-Miete muss zwischen 100-5000 Euros sein");
        }
    }

    // print methode
    public void printWohnung(){
        if (balkon) {
            System.out.println("Wohnung " + adresse + ", 1050 Wien, " + groesse + "m², " + anzahlZimmer + " Zimmer (mit Balkon), " + "Monats-Miete " + monatsMiete + " Euros." );
        } else {
            System.out.println("Wohnung " + adresse + ", 1050 Wien, " + groesse + "m², " + anzahlZimmer + " Zimmer , " + "Monats-Miete " + monatsMiete + " Euros." );
        }
    }
}