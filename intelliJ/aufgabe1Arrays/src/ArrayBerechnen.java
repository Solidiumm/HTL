import java.util.Arrays;

public class ArrayBerechnen {

    private int[] werte = {0,1,2,3,4,5,6,7,8,9}; ;



    public boolean vorhanden(int zahl){
        for (int i = 0; i < werte.length; i++) {
            if (zahl ==  werte[i]) {
                System.out.println("true");
                return true;
            }
        }
        System.out.println("false");
        return false;
    }

    public int minimum(){
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < werte.length; i++) {
            if (werte[i] < min) {
                min = werte[i];
            }
        }
        return min;
    }

    public int maximum(){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < werte.length; i++) {
            if (werte[i] > max) {
                max = werte[i];
            }
        }
        return max;
    }

    public int summe(){
        int sum = 0;
        for (int i = 0; i < werte.length; i++) {
            sum += werte[i];
        }
        return sum;
    }

    public int average(){
        int sum = 0;
        for (int i = 0; i < werte.length; i++) {
            sum += werte[i];
        }
        return sum/werte.length;
    }



    public String toString() {
        String str ="Messwerte: \n";
        str+= Arrays.toString(werte) + "\n";
        str += minimum()+"\n";
        str += maximum()+"\n";
        str += summe()+"\n";
        str += average()+"\n";
        return str;
    }
}
