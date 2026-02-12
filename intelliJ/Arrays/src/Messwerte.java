import java.util.Arrays;

public class Messwerte {

    private double[] werte = {0,1,2,3,4,5,6,7,9};

    public Messwerte() {
        System.out.println("Konstruktor Messwerte");
    }

    public double durschnittsWert() {
        double sum = 0.0;

        if (werte.length != 0) {
            for (int i = 0; i < werte.length; i++) {
                sum += werte[i];
            }
        } else {
            System.out.println("Fehler: Nicht moeglich");
            return 0.0;
        }
        return sum/werte.length;
    }

    @Override
    public String toString() {
        String str = "Werte : ";
        for (int i = 0; i < this.werte.length; i++) {
            str += this.werte[i] + ", ";
        }
        str += "Durschnitt: " + durschnittsWert();
        return str;
    }
}
