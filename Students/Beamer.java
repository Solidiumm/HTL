
public class Beamer {

    private boolean eingeschaltet;
    private String raum;
    private int restzeit;

    // Konstruktor

    public Beamer() {
        this.raum = "C2.14";
        this.restzeit = 50;
        this.eingeschaltet = false;
    }
    
    public Beamer(String raum, int restzeit) {
        setRaum(raum);
        setRestzeit(restzeit);
        this.eingeschaltet = false;
    }

    // Get und Set methode

    public boolean isEingeschaltet() {
        return this.eingeschaltet;
    }

    public String getRaum() {
        return this.raum;
    }

    public int getRestzeit() {
        return this.restzeit;
    }

    public void setRaum(String raum) {
        if (raum != null && !raum.isBlank()) {
            this.raum = raum;
        } else {
            System.out.println("FEHLER : ungültige Raum");
        }
    }

    public void setRestzeit(int restzeit) {
        if (restzeit >= 0) {
            this.restzeit = restzeit;
        } else {
            System.out.println("FEHLER : ungültige Restzeit");
        }
    }

    public void einschalten() {
        if (!this.eingeschaltet) {
            if(this.restzeit > 0){
                this.eingeschaltet = true;
                this.restzeit--; 
            }
        }

    }

    public void ausschalten() {
        this.eingeschaltet = false;
    }

    public void runterwerfen() {
        this.restzeit = 0;
        this.eingeschaltet = false;
    }

    public void reparieren() {
        if (this.restzeit < 5 ) {
            this.restzeit += 50;
        } else {
            System.out.println("FEHLER : Beamer braucht kein Reparatur");
        }
    }

    public String toString() {
        String str = "" ;
        if (this.restzeit == 0 && eingeschaltet) {
            str += "Beamer in Raum " + raum + " (eingeschaltet), Restzeit: " + restzeit + " h, Ende der Lebensdauer erreicht";
            return str;
        } else if (this.restzeit == 0 && !eingeschaltet) {
            str += "Beamer in Raum " + raum + " (ausgeschaltet), Restzeit: " + restzeit + " h, KAPUTT!";
            return str;
        } else if (eingeschaltet) {
            str += "Beamer in Raum " + raum + " (eingeschaltet), Restzeit: " + restzeit + " h";
            return str;
        } else {
            str += "Beamer in Raum " + raum + " (ausgeschaltet), Restzeit: " + restzeit + " h";
            return str;
        }
    }

    public void print() {
        System.out.println(this);
    }
}