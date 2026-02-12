import java.util.Arrays;
public class Sortieren
{

    public static void sortieren() {
        int[] a = {9,8,15,-3,0,0};
        for (int j = 0 ; j < a.length ; j++) {
            for (int i = 0 ; i < a.length -1; i++) {
                if (a[i+1] < a[i]) {
                    int temp = a[i+1];
                    a[i+1] = a[i];
                    a[i] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(a));
    }
}