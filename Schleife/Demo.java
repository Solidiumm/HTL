
public class Demo
{
    public static void printZahlen(int n) {
        for (int i = 0 ; i < n ; i++) {
            System.out.print(i);
            if (i == n-1) {

            }else {
                System.out.print(",");
            }
        }
    }

    /*
     * 1) Parameter start, ende : Start bis ende zahlen strat < ende
     *      dwhile, for, do while
     */

    public static void printZahlenStartEndeFor(int start, int ende) {
        for (int i = start ; i < ende + 1 ; i++) {
            System.out.print(i);
            if (i == ende) {

            }else {
                System.out.print(",");
            }
        }
    }

    public static void printZahlenStartEndeWhile(int start, int ende) {
        while (start < ende) {
            System.out.print(start);
            if (start == ende) {

            }else {
                System.out.print(",");
            }
            start++;
        }

    }

    public static void printZahlenStartEndeDWhile(int start, int ende) {
        do  {
            System.out.print(start);
            if (start == ende) {

            }else {
                System.out.print(",");
            }
            start++;
        } while (start < ende);

    }

    /*
     * 2) Parameter start, ende, inkrement : Start bis ende zahlen start < ende
     *      dwhile, for, do while
     */

    public static void printZahlenStartEndeInkrement(int start, int ende, int inkrement) {
        for (int i = start ; i < ende + 1 ; i += inkrement) {
            System.out.print(i);
            if (i == ende) {

            }else {
                System.out.print(",");
            }
        }
    }

    /*
     * 3) Abwärtzählen : Parameter start, ende, inkrement : Start bis ende zahlen start > ende
     *      dwhile, for, do while
     */

    public static void printAbwaertzaaehlenStartEndeInkrement(int start, int ende) {
        if (start > ende) {
            for (int i = start ; i > ende ; i--) {
                System.out.print(i);
                if (i == ende+1) {

                }else {
                    System.out.print(",");
                }
            }
        }

    }

    public static void summe(int n) {
        int summe = 0;
        for (int i = 1 ; i <= n ; i++) {
            summe += i;
        }
        System.out.println(summe);
        int vergleich = (n*(n+1))/2;
        System.out.println(vergleich);
    }

    public static String buildLine(int laenge) {

        String line = null;
        if (laenge >= 0) {
            line = "";
            int pos = 0;
            while (pos < laenge) {
                line += "*";
                pos++;
            }
            // line += "\n";
        } else {
            System.out.println("FEHLER: ungueltige Laenge");            
        }
        return line;
    }

    public static void zeichneLinie1(int laenge) {
        System.out.println(buildLine(laenge));
    }

    public static void zeichneRechteck(int hohe, int breite) {
        for (int i = 0 ; i < hohe ; i++) { // hoehe (zeilen)
            /**
            for (int j = 0 ; j < breite ; j++ ) { // breite (spalten)
            System.out.print("*");
            }
            System.out.println();
            }
             */
            Demo.zeichneLinie1(breite);
        }
    }

    public static void zeichneQuadrat(int seitenlaenge) {
        zeichneRechteck(seitenlaenge, seitenlaenge);
    }

    public static void zeichneQuadratInnerhalbPunkt(int hohe, int breite) {
        for (int i = 0 ; i < hohe ; i++) { // hoehe (zeilen)
            for (int j = 0 ; j < breite ; j++ ) { // breite (spalten)
                if (i == 0 || i == hohe -1 || j == 0 || j == breite -1) {
                    System.out.print("#"); 
                } else {
                    System.out.print("."); 
                }

            }
            System.out.println();
        }
    }
}

