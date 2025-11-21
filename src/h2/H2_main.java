package h2;

import java.lang.Math;

public class H2_main {
    public static void main(String[] args) {
        int n = 6734;
        int digits = 0;
        int[] a = new int[9];
        for (int index = 0; index < a.length; index++) {
            a[index] = 0;
        }

        /*
         * for (int i = 0; i < a.length; i++) {
         * digits += String.valueOf(Math.abs(a[i])).length();
         * }
         * System.out.println(digits);
         */
        // Na toll da hab ich den Hinweis nicht gelesen das die Zahl nichtnegativ ist
        // aber naja
        digits = String.valueOf(Math.abs(n)).length();
        for (int i = 0; i < String.valueOf(n).length(); i++) {
            a[i] = Integer.parseInt(String.valueOf(String.valueOf(n).charAt(i)));
            // System.out.println(a[i]);
        }

    }
}
