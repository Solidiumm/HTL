public class TicketAutomat {

    private String standort;
    private int ticketPreis;
    private int eingeworfenesGuthaben;
    private int gesamtEinnahmen;

    // Konstruktor

    public TicketAutomat(int ticketPreis) {
        this.standort = "Westbahnhof";
        setTicketPreis(ticketPreis);
    }

    // Set / Get Metohden
    


    public void setTicketPreis(int ticketPreis) {
        if (ticketPreis >= 0) {
            this.ticketPreis = ticketPreis;
        }
    }

    public int getTicketPreis() {
        return this.ticketPreis;
    }

    public int getEingeworfenesGuthaben() {
        return this.eingeworfenesGuthaben;
    }

    public int getGesamtEinnahmen() {
        return this.gesamtEinnahmen;
    }

    // Andere Methoden

    public void einwerfen(int betrag) {
        if (betrag >= 0) {
            this.eingeworfenesGuthaben += betrag;
        }
    }

    public String ticketString() {
        String separator = "###############################";
        String titel = "   FAHRSCHEIN\n";
        String standort = "     Standort:  " + this.standort;
        String preis = "     Preis:     " + this.ticketPreis + " Euro\n";
        String gruss = "   Gute Fahrt!";
        String str = separator + "\n\n"
            + titel + "\n"
            + standort + "\n"
            + preis + "\n"
            + gruss + "\n\n"
            + separator;
        System.out.println(str);
        return str;
    }

    public boolean ticketDrucken() {
        if (this.eingeworfenesGuthaben >= this.ticketPreis) {
            this.eingeworfenesGuthaben -= this.ticketPreis;
            this.gesamtEinnahmen += this.ticketPreis;
            this.ticketString();
            return true;
        } else {
            int restZuEinwerfen = this.ticketPreis - this.eingeworfenesGuthaben;
            System.out.println("Nicht genug Geld eingeworfen. Bitte noch " + restZuEinwerfen +" Euros einwerfen");
            return false;
        }
    }

    public int wechselGeldAuszahlen() {
        int wechselGeld = this.eingeworfenesGuthaben;
        this.eingeworfenesGuthaben = 0;
        return wechselGeld;
    }
    
    public String toString() {
        /*
         * if gesamtEinnahmen == 0 --> pas de billet acheter
         * 
         * if gesamtEinnahmen == ticketPreis && eingeworfen--> 1 billet acheter
         * if gesamtEinnahmen == x * ticketPreis --> x / ticketPreis = nb billet acheter
         * 
        */
        String str = "";
        if (this.gesamtEinnahmen == 0) {
            str += "Einwerfen " + this.getEingeworfenesGuthaben() + " ==> Wechselgeld Auszahlen -> " + this.wechselGeldAuszahlen() + "c (eingeworfen: " + this.getEingeworfenesGuthaben() +"c)";
        } 
        return str;
    }
    
    public void print(){
        System.out.println(this);
    }
}