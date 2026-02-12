public class Auto
{
    private String name;
    private int eingenGewicht;
    private Person fahrer;
    private Person beiFahrer;
    private Person rueckbank;

    public Auto() {
        setName("Audi");
        setEingenGewicht(2000);
    }

    public Auto(String name, int eingenGewicht) {
        setName(name);
        setEingenGewicht(eingenGewicht);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public int getEingenGewicht() {
        return this.eingenGewicht;
    }

    public void setEingenGewicht(int eingenGewicht) {
        if (eingenGewicht >= 600 && eingenGewicht <= 3000) {
            this.eingenGewicht = eingenGewicht;
        }
    }

    public boolean einsteigen(Person person) {
        if (person == null) {
            System.out.println("Fehler: kein person gegeben");
            return false;
        }
        
        if (this.fahrer == null && person.hasFuehrerschein()) {
            this.fahrer = person;
        } else if (this.beiFahrer == null) {
            this.beiFahrer = person;
        } else if (this.rueckbank == null) {
            this.rueckbank = person;
        } else {
            System.out.println("Kein platz frei");
        }
        return true;
    }

    public boolean aussteigen(Person person) {
        if (person == null) {
            System.out.println("Fehler: kein person gegeben");
            return false;
        }
        
        if (this.fahrer == person ) {
            this.fahrer = null;
        } else if (this.beiFahrer == person) {
            this.beiFahrer = null;
        } else if (this.rueckbank == person) {
            this.rueckbank = null;
        } else {
            System.out.println("Diese Person befindet sich nicht im Auto.");
            return false;
        }
        return true;
    }

    public double gesamtGewicht() {
        double countGesamtGewicht = getEingenGewicht();
        if (this.fahrer != null) {
            countGesamtGewicht += this.fahrer.getGewicht();
        }
        
        if (this.beiFahrer != null) {
            countGesamtGewicht += this.beiFahrer.getGewicht();
        }
        
        if (this.rueckbank != null) {
            countGesamtGewicht += this.rueckbank.getGewicht();
        }
        
        return countGesamtGewicht;
    }
    
    public String toString() {
        String str = "Auto: " + this.name + ", Eingengewicht " + this.eingenGewicht + "kg\n" + 
                     "-----------------------------------------------------------------\n" + 
                     "Fahrer: " + ((this.fahrer == null ? "--frei--\n" : this.fahrer.getName() + " (" + ((this.fahrer.isMaennlich() ? "m" : "w")) + "), Groesse: " + this.fahrer.getGroesse() + " cm, Gewicht: " + this.fahrer.getGewicht() + " kg\n")) + 
                     "Beifahrer: " + ((this.beiFahrer == null ? "--frei-\n" : this.beiFahrer.getName() + " (" + ((this.beiFahrer.isMaennlich() ? "m" : "w")) + "), Groesse: " + this.beiFahrer.getGroesse() + " cm, Gewicht: " + this.beiFahrer.getGewicht() + " kg\n")) + 
                     "Rückbank: " + ((this.rueckbank == null ? "--frei--\n" : this.rueckbank.getName() + " (" + ((this.rueckbank.isMaennlich() ? "m" : "w")) + "), Groesse: " + this.rueckbank.getGroesse() + " cm, Gewicht: " + this.rueckbank.getGewicht() + " kg\n")) + 
                     "-----------------------------------------------------------------";
        return str;
    }
    
    public void printFahrzeug() {
        System.out.println(this);
    }
}