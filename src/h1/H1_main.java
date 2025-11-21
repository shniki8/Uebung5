package h1;

public class H1_main {
    public static void main(String[] args) {
        int[] myArray = new int[5];
        int[] myArray2 = new int[5];
        int t = 0;
        int t2 = 0;
        for (int i = 0; i < myArray.length; i++) {
            myArray[i] = i;
        }

        for (int i = 0; i < myArray.length / 2; i++) {
            t = myArray[i];
            t2 = myArray[myArray.length - 1 - i];
            myArray[i] = t2;
            myArray[myArray.length - 1 - i] = t;
        }
        for (int i = 0; i < myArray.length; i++) {
            System.out.println(myArray[i]);

        }

        /*
         * // keine Ahnung wie getestet wird deswegen mache ich das lieber nicht mit 2
         * // Arrays falls die größe variabel sein soll
         * for (int i = 0; i < myArray.length; i++) {
         * myArray[i] = i;
         * myArray2[i] = i;
         * }
         * for (int i = 0; i < myArray.length; i++) {
         * myArray[i] = myArray2[myArray2.length - 1 - i];
         * 
         * }
         * for (int i = 0; i < myArray.length; i++) {
         * System.out.println(myArray[i]);
         * 
         * } //
         */

    }
}
