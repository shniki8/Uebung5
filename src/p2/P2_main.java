package p2;

public class P2_main {
    public static void main(String[] args) {
        int[] numbers = new int[3];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i * i;
        }
        int max = 0;
        int minIndex = 10;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                minIndex = i;
            }

        }
        System.out.println(max);
        System.out.println(minIndex);
    }
}
