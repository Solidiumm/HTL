public class Quadrat
{
    private int seitenLeange;

    public Quadrat() {
        this.seitenLeange = 12;
    }

    public Quadrat(int seitenLeange) {
        setSeitenLeange(seitenLeange);
    }

    public void setSeitenLeange(int seitenLeange) {
        if (seitenLeange > 0) {
            this.seitenLeange = seitenLeange;
        } else {
            System.out.println("Fehler: ungueltige Leange: " + seitenLeange);
        }
    }

    public int getSeitenLeange() {
        return this.seitenLeange;
    }

    public void zeichneQuadratMitRand() {
        for (int zeile = 0 ; zeile < this.seitenLeange ; zeile++) {
            for (int spalte = 0 ; spalte < this.seitenLeange ; spalte++) {
                if(zeile == 0 || zeile == seitenLeange-1 || spalte == 0 || spalte == seitenLeange-1) {
                    System.out.print(" @ ");
                } else {
                    System.out.print(" . ");
                }
            }
            System.out.println();
        }
    }

    public void zeichneQuadratMitDiagonal() {
        for (int zeile = 0 ; zeile < this.seitenLeange ; zeile++) {
            for (int spalte = 0 ; spalte < this.seitenLeange ; spalte++) {
                if(zeile == 0 || zeile == seitenLeange-1 || spalte == 0 || spalte == seitenLeange-1) {
                    System.out.print(" @ ");
                } else if (zeile == spalte || zeile == seitenLeange-1 - spalte) {
                    System.out.print(" 0 ");
                } else {
                    System.out.print(" . ");
                }

            }
            System.out.println();
        }
    }

    public void zeichneRechtwinkligesDreieck(int hoehe) {
        for (int i = 0 ; i < hoehe ; i++) {
            for (int j = 0 ; j < 2*i +1  ; j += 2 ) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }

    public static void zeichneDreieck(int hoehe) {
        for (int i = 0 ; i < hoehe ; i++) {
            int stern = 2 * i +1;
            for (int j = 0 ; j < hoehe - i - 1 ; j++) {
                System.out.print(" ");
            }
            for (int k = 0 ; k < stern ; k++) {
                System.out.print("*");
            }
            for (int j = 0 ; j < hoehe - i - 1 ; j++) {
                System.out.print("  ");
            }
            System.out.println();
        }
    }


    public String toString() {
        return "Quadrat mit SeitenLeange " + seitenLeange;
    }

    public void print() {
        System.out.println(this);
    }
}