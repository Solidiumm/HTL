import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Vektor b = new Vektor(3);
        b.vektorFuellen(1);
        b.vektorFuellen(2);
        b.vektorFuellen(3);

        System.out.println(Arrays.toString(b.getMenge()));
        Vektor c = new Vektor(3);
        c.vektorFuellen(1);
        c.vektorFuellen(2);
        c.vektorFuellen(3);
        System.out.println(Arrays.toString(c.getMenge()));

        System.out.println(Arrays.toString(b.vektorAddieren(c)));

        System.out.println(b.vektorMultiplizieren(c));
    }
}