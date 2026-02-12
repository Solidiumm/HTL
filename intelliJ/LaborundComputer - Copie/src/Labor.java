// einfügen i = i-1
// entfernen i = i+1

public class Labor {

    private String name;

    private Computer[] computer;


    private int anzahl;

    public Labor() {
        setName("Labor1");
        this.computer = new Computer[6];
        anzahl = 0; // Erste Frei Index
    }

    public Labor(String name, int maxAnzahlComputer) {
        setName(name);
        this.computer = new Computer[maxAnzahlComputer];
        anzahl = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            System.out.println("Fehler: ungueltiger Name.");
        }
    }

    public Computer getComputer(int platz) {
        if (platz >= 0 && platz < anzahl) {
            return computer[platz];
        } else {
            System.out.println("Fehler: ungueltiger Parameter platz " + platz);
            return null;
        }
    }

    public void hinzufuegen(Computer comp) {
        // [null,null,null,null,null,null]
        // [c0,c1,c2,c3,c4,c5]
        // computer.length = 6;
        if (comp != null) {
            if (anzahl < computer.length) {
                computer[anzahl++] = comp;
            } else {
                System.out.println("Fehler: array voll");
            }
        } else {
            System.out.println("Fehler: ungueltiger Computer (null).");
        }

    }

    public void einfuegen(int platz, Computer comp) {

        if (comp != null) {
            if (platz >= 0 && platz < computer.length) {
                if (anzahl < computer.length) {
                    //  0   1   2   3    4    5
                    // [C1,C2,null,null,null,null]
                    // [C1,C3,C2,null,null,null]

                    // i = 1
                    // platz 1
                    for (int i = anzahl; i > platz ; i--) {
                        computer[i] = computer[i-1];
                    }
                    computer[platz] = comp;
                    anzahl++;
                } else {
                    System.out.println("Fehler: array voll");
                }
            } else {
                System.out.println("Platz ungueltieg");
            }

        } else {
            System.out.println("Fehler: ungueltiger Computer (null).");

    }

    public boolean vorhanden(Computer comp) {
        //  0   1   2   3    4    5
        // [C1,C2,null,null,null,null]
        // C2
        // vorhanden(C2);
        if (comp != null) {
            for (int i = 0; i < anzahl; i++) {
                if (computer[i] == comp) {
                    return true;
                }
            }
            return false;
        } else {
            System.out.println("Fehler: ungueltiger Computer (null).");
            return false;

    }

    public Computer entfernen(String name) {


    }

        public Computer entfernen(int platz) {
            Computer ret = null;
            if (platz >= 0 && platz < anzahl) {
                ret = computer[platz];
                for (int i=platz; i<anzahl; i++) {
                    computer[i] = computer[i+1];
                }
                anzahl--;
            }
            return ret;
        }

    public boolean entfernen(Computer comp) {
        return false; // TODO
    }

    public int anzahlComputer() {
        return anzahl;
    }

    public int anzahlSSD() {

    }

}

public double durchschnittlicherSpeicher() {

}

public String toString() {
    String str = "";
    str += "Labor: " + name + "\n";
    str += "---------------------------------------\n";
    for (int i=0; i<anzahl; i++) {
        str += "Platz " + i + ": " + computer[i] + "\n";
    }
    return str;
}

public void printLabor() {
    System.out.println(this);
}
}