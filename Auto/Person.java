public class Person {
    private String name;
    private boolean maennlich;
    private boolean fuehrerschein;
    private double groesse; // in cm
    private double gewicht; // in kg

    public Person() {
        setName("Toto");
        setMaennlich(true);
        setFuehrerschein(true);
        setGroesse(180.0);
        setGewicht(80.0);
    }

    public Person(String name, boolean maennlich,boolean fuererschein , double groesse, double gewicht) {
        setName(name);
        setMaennlich(maennlich);
        setFuehrerschein(fuererschein);
        setGroesse(groesse);
        setGewicht(gewicht);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            System.out.println("Fehler: Name darf nicht null oder leer sein!");
        }
    }

    public boolean isMaennlich() {
        return maennlich;
    }

    public void setMaennlich(boolean maennlich) {
        this.maennlich = maennlich;
    }
    
     public boolean hasFuehrerschein() {
        return this.fuehrerschein;
    }
    
    public void setFuehrerschein(boolean fuehrerschein) {
        this.fuehrerschein = fuehrerschein;
    }

    public double getGroesse() {
        return groesse;
    }

    public void setGroesse(double groesse) {
        if (groesse >= 110 && groesse <= 220) {
            this.groesse = groesse;
        } else {
            System.out.println("Fehler: Größe muss zwischen 110 und 220 cm liegen!");
        }
    }

    public double getGewicht() {
        return gewicht;
    }

    public void setGewicht(double gewicht) {
        if (gewicht >= 30 && gewicht <= 150) {
            this.gewicht = gewicht;
        } else {
            System.out.println("Fehler: Gewicht muss zwischen 30 und 150 kg liegen!");
        }
    }

    public double bmiBerechnen() {
        double groesseInMeter = groesse / 100.0;
        groesseInMeter = groesseInMeter * groesseInMeter;
        double bmi = gewicht / groesseInMeter;
        return bmi;
    }

    public void bmiAusgeben() {
        double bmi = bmiBerechnen();
        if (maennlich) {
            if (bmi < 20.0) {
                System.out.println(bmi + "Sie sind Untergewicht");
            }else if (bmi >= 20 && bmi <= 25.0) {
                System.out.println(bmi + "Sie sind Normalgewicht");
            }else {
                System.out.println(bmi + "Sie sind Übergewicht");
            }
        } else {
            if (bmi < 19.0) {
                System.out.println(bmi + "Sie sind Untergewicht");
            }else if (bmi >= 19 && bmi <= 24.0) {
                System.out.println(bmi + "Sie sind Normalgewicht");
            }else {
                System.out.println(bmi + "Sie sind Übergewicht");
            }
        }
    }

    public String toString() {
        return "Name='" + name + '\'' +
        ", Geschlecht=" + (maennlich ? "männlich" : "weiblich") +
        ", Größe=" + groesse + " cm" +
        ", Gewicht=" + gewicht + " kg ";
    }


    public void print() {
        System.out.println(this);
    }
}    
