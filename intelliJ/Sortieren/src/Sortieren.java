public class Sortieren {

    public static void bubbleSort(int[] a ){
        for (int j = 0 ; j < a.length ; j++) {
            for (int i = 0 ; i < a.length -1; i++) {
                if (a[i+1] < a[i]) {
                    vertauschen(a, i, i + 1);
                }
            }
        }
    }

    public static void bubbleSortOptimiert(int[] a ){
        int durchlauf = 1;
        for (int j = 0 ; j < a.length ; j++) {
            for (int i = 0 ; i < a.length - durchlauf; i++) {
                if (a[i+1] < a[i]) {
                    vertauschen(a, i, i + 1);
                }
            }
            durchlauf++;
        }
    }

    private static void vertauschen(int[] a, int i , int j){
        if (i < a.length && j < a.length) {
            //tauschen
                int temp = a[i+1];
                a[i+1] = a[i];
                a[i] = temp;

        } else {
            System.out.println("Fehler");
        }
    }

    public static void insertionSort(int[] a){
        for (int i = 1; i < a.length; i++) {
            for (int j = i; j > 0; j--) {
                if (a[j] < a[j-1]) {
                    vertauschen(a, j, j-1);
                } else {
                    break;
                }
            }
        }
    }

    public static void selectionSort() {

    }

}
