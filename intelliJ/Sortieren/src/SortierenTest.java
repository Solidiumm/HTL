import org.junit.jupiter.api.Test;

import java.util.Arrays;

class SortierenTest {
    private int[] a = {3, -4, 9, 6, 0, -4, 5, 7, 1};

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
    }

    @org.junit.jupiter.api.Test
    void bubbleSort() {
        System.out.println("Werte" + Arrays.toString(a));
        Sortieren.bubbleSort(a);
        System.out.println("Sortiert" + Arrays.toString(a));
        for (int i =0 ; i < a.length -1; i++) {
            assert(a[i] <= a[i+1]);
        }
    }

    @org.junit.jupiter.api.Test
    void bubbleSortOptimiert() {
        System.out.println("Werte" + Arrays.toString(a));
        Sortieren.bubbleSortOptimiert(a);
        System.out.println("Sortiert" + Arrays.toString(a));
        for (int i =0 ; i < a.length -1; i++) {
            assert(a[i] <= a[i+1]);
        }
    }


    @Test
    void insertionSort() {
        System.out.println("Werte" + Arrays.toString(a));
        Sortieren.insertionSort(a);
        System.out.println("Sortiert" + Arrays.toString(a));
        for (int i =0 ; i < a.length -1; i++) {
            assert(a[i] <= a[i+1]);
        }
    }
}