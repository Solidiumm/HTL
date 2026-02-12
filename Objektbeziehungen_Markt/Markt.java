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
        boolean essenStand = stand.hasEssen();
        int countEssenStand = anzahlEssensStaende();

        if (countEssenStand == 1 && essenStand) {
            System.out.println("Fehler : Es gibt schon ein Essenstand im Markt");
            return false;
        }
        if (stand != null) {
            if (this.pos1 == null) {
                this.pos1 = stand;
            } else if (this.pos2 == null) {
                this.pos2 = stand;
            } else if (this.pos3 == null) {
                this.pos3 = stand;
            } else if (this.pos4 == null) {
                this.pos4 = stand;
            }
        } else {
            System.out.println("FEHLER : ungueltige Stand");
            return false;
        }
        return true;
    }

    public int anzahlStaende() {
        int countStaende = 0;
        Stand[] positionStand = {this.pos1, this.pos2, this.pos3, this.pos4};
        for (int i = 0; i < positionStand.length; i++) {
            if (positionStand[i] != null) {
                countStaende++;
            }
        }
        return countStaende;
    }

    public int anzahlEssensStaende() {
        int countEssenStaende = 0;
        Stand[] positionStand = {this.pos1, this.pos2, this.pos3, this.pos4};
        for (int i = 0; i < positionStand.length; i++) {
            if (positionStand[i] != null) {
                if (positionStand[i].hasEssen()) {
                    countEssenStaende++;
                }
            }
        }
        return countEssenStaende;
    }

    public int anzahlFreiePlaetze() {
        int countFreiePlaetze = 0;
        Stand[] positionStand = {this.pos1, this.pos2, this.pos3, this.pos4};
        for (int i = 0; i < positionStand.length; i++) {
            if (positionStand[i] == null) {
                countFreiePlaetze++;
            }
        }
        return countFreiePlaetze;
    }

    public String toString() {
        int count = 1;
        Stand[] stand = {this.pos1,this.pos2,this.pos3,this.pos4};
        String str = "";
        str += "Name: " + this.name + "\n";
        str += "Stadt: " + this.stadt + "\n";
        str+= "--------------------------------------\n";
        for (int i = 0; i < stand.length; i++ ) {
            Stand einStand = (stand[i] != null) ? stand[i] : null;
            if (einStand != null) {
                str += "Stand " + count + ": " + einStand + "\n";   
            } else {
                str += "Stand " + count + ":  -leer-\n";
            }
            count++;
        }
        str += "--------------------------------------";
        return str;
    }

    public void printMarkt() {
        System.out.println(this);
    }
}