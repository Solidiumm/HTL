
public class Klasse {

    private String name;
    private Student stud1;
    private Student stud2;
    private Student stud3;

    public Klasse() {
        setName("3AKIF");    
    }

    public Klasse(String name) {
        setName(name);
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            System.out.println("FEHLER: ungueltiger Name");
        }
    }

    public String getName() {
        return name;
    }

    /**
     * TODO Rueckgabewert boolean: Inskribtion erfolgreich
     */
    public boolean inskribieren(Student neu) {
        if (neu != null) {
            if (this.stud1 == null) {
                this.stud1 = neu;
            } else if (this.stud2 == null) {
                this.stud2 = neu;
            } else if (this.stud3 == null) {
                this.stud3 = neu;
            } else {
                System.out.println("Klasse voll, kann nicht inskribieren");
                return false;
            }
        } else {
            System.out.println("Fehler: ungueltiger Student");
            return false;
        }
        return true;
    }

    /**
     * Entfernt alle Referenzen auf den uebergebenen Studenten
     */
    public void entfernen(Student stud) {
        // TODO
        if (stud != null) {
            if (stud1 == null ) {
                stud1 = null;
            } else if (stud2 == null) {
                stud2 = null;
            } else if  (stud3 == null) {
                stud3 = null;
            } else {
                System.out.println("Student nicht in Klasse");
            }
        } else {
            System.out.println("Fehler: Parameter is null");
        }
    }

    /**
     * Entfernt ersten Studenten mit uebereinstimmendem Namen, 
     * und gib Referenz auf diesen Studenten als Rueckgabewert zurueck.
     */
    public Student entfernen(String name) {
        // TODO 
        Student studentEntfernt = null;
        if (stud1 != null && stud1.getName().equals(name)) {
            studentEntfernt = stud1;
            stud1 = null;
        } else if(stud1 != null && stud2.getName().equals(name)) {
            studentEntfernt = stud2;
            stud2 = null;
        } else if (stud1 != null && stud3.getName().equals(name)) {
            studentEntfernt = stud3;
            stud3 = null;
        }
        return studentEntfernt;
    }

    public int anzahlStudenten() {
        int anzahl = 0;
        if (stud1 != null ) {
            anzahl++;
        }
        if (stud2 != null) {
            anzahl++;
        }
        if  (stud3 != null) {
            anzahl++;
        }
        return anzahl;
    }

    public double durschnittsAlter() {
        int summeGeburtsjahr = 0;
        if (stud1 != null ) {
            summeGeburtsjahr+= stud1.getGeburtsjahr();
        }
        if (stud2 != null) {
            summeGeburtsjahr+= stud2.getGeburtsjahr();
        }
        if  (stud3 != null) {
            summeGeburtsjahr+= stud2.getGeburtsjahr();
        }
        int anzahl = anzahlStudenten();
        if (anzahl > 0) {
            double durschnittsGeburtsjahr = (double)summeGeburtsjahr / anzahl;
            return 2025.0 - durschnittsGeburtsjahr;
        } else {
            System.out.println("FEHLER : keine Studenten vorhanden");
            return -1.0;
        }
    }

    public String toString() {
        String str = "Klasse " + name + "\n";
        if (stud1 != null) {
            str += stud1 + "\n";
        } else {
            str += "freier Platz\n";
        }
        str += ((stud2 != null) ? stud2 : "freier Platz") + "\n";
        str += ((stud3 != null) ? stud3 : "freier Platz") + "\n";
        return str;
    }

    public void print() {
        System.out.println(this);
    }
}