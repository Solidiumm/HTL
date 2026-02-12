public class Pyramide
{
    public static void abstand(int hoehe,int i) {
        for (int j = 0 ; j < hoehe - i - 1 ; j++) {
                System.out.print(" ");
            }
    }
    
    public static void sternZeichnen(int stern) {
        for (int k = 0 ; k < stern ; k++) {
                System.out.print("*");
            }
    }

    public static void zeichneDreieck(int hoehe) {
        for (int i = 0 ; i < hoehe ; i++) {
            int stern = 2 * i +1;
            Pyramide.abstand(hoehe,i);
            Pyramide.sternZeichnen(stern);
            Pyramide.abstand(hoehe,i);
            System.out.println();
        }
    }
    

}