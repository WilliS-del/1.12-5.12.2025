package h2;

import java.util.Arrays;

public class H2_main {

    public static int[] change(int[] a, int[] b, int start, int end) {

        // Fall 3: end <= start → leeres Array
        if (end <= start) {
            return new int[0];
        }

        // Prüfe, ob Inhalt identisch ist (compare == 0)
        boolean identical = Arrays.compare(a, b) == 0;

        // Fall 1: Inhalte nicht identisch → Kopie von a zurückgeben
        if (!identical) {
            return Arrays.copyOf(a, a.length);
        }

        // Fall 2: Inhalte identisch → sortieren + Teilbereich zurückgeben
        Arrays.sort(a);
        return Arrays.copyOfRange(a, start, end); // end exklusiv
    }

    public static void main(String[] args) {
        // Beispieltests aus der Aufgabe:

        System.out.println(Arrays.toString(change(new int[]{2,7,1,9},
                                                   new int[]{5,6,7},
                                                   2,4)));
        // → [2, 7, 1, 9]

        System.out.println(Arrays.toString(change(new int[]{2,7,1,9},
                                                   new int[]{2,7,1,9},
                                                   2,4)));
        // sortiert: [1,2,7,9]
        // → [7, 9]

        System.out.println(Arrays.toString(change(new int[]{2,7,1,9},
                                                   new int[]{2,7,1,9},
                                                   3,2)));
        // → []
    }
}
