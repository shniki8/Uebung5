package p3;

public class P3_main {
    public static void main(String[] args) {
        int[][] array = new int[3][3];
        int[][] array2 = new int[3][3];

        int sum = 0;

        for (int i = 0; i < array.length; i++)
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = i + 1;
            }

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = array[i][j] + 1;
                sum += array[i][j];
            }
        }
        System.out.println("Sum: " + sum);
        for (int i = 0; i < array.length; i++)
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j]);
                if ((i % 2) == 0) {
                    System.out.println();
                }
            }
        printMatrix(array);
        System.out.println();

        // undo +1
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = array[i][j] - 1;

            }
        }

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array2[i][j] = array[j][i];
            }
        }

        printMatrix(array2);

    }

    public static void printMatrix(int[][] arr) {
        System.out.println("TEST");
        int w = 0;
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i][w]);
            if (i == (arr.length - 1) && w < arr[i].length - 1) {
                i = -1;
                w++;
                System.out.println();

            }

        }
    }
}
