public class Markt
{
    private String name;
    private String stadt;
    private Stand pos1;
    private Stand pos2;
    private Stand pos3;
    private Stand pos4;

    public Markt() {
        setName("Heumarkt");
        setStadt("Wien");
    }

    public Markt(String name, String stadt) {
        setName(name);
        setStadt(stadt);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public String getStadt() {
        return this.stadt;
    }

    public void setStadt(String stadt) {
        if (stadt != null && !stadt.isBlank()) {
            this.stadt = stadt;
        }
    }

    public boolean standHinzufuegen(Stand stand) {
        if (stand == null) {
            System.out.println("Fehler: Stand kann nicht null sein");
            return false;
        } else {
            if (this.pos1 == null) {
                this.pos1 = stand;
                return true;
            } else if (this.pos2 == null) {
                this.pos2 = stand;
                return true;
            } else if (this.pos3 == null) {
                this.pos3 = stand;
                return true;
            } else if (this.pos4 == null) {
                this.pos4 = stand;
                return true;
            } else {
                System.out.println("Fehler: Kein Platz mehr");
                return false;
            }
    }
}

    public int anzahlStaende() {
        int count = 0;
       if (this.pos1 != null) {
           count++;
       }
       
       if (this.pos2 != null) {
           count++;
       }
       
       if (this.pos3 != null) {
           count++;
       }
       
       if (this.pos4 != null) {
           count++;
       }
       return count;
    }

    public int anzahlEssensStaende() {
        int anzahlEssen = 0 ;
        if (this.pos1.hasEssen()) {
            anzahlEssen++;
        }
        
        if (this.pos2.hasEssen()) {
            anzahlEssen++;
        }
        
        if (this.pos3.hasEssen()) {
            anzahlEssen++;
        }
        
        if (this.pos4.hasEssen()) {
            anzahlEssen++;
        }
        
        return anzahlEssen;
       
    }

    public int anzahlFreiePlaetze() {
        
    }
    
    public String toString() {
        
    }
    
    public void printMarkt() {
        
    }
    
    public String toString(){
        
    }
}