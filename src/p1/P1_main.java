package p1;

public class P1_main {
    public static void main(String[] args) {
        System.out.println("Vorgabe: ");
        int x = 0;
        while (x <= 10) {
            x = x + 1;
            System.out.println(x);
        }
        System.out.println("For: ");
        int y = 0;
        for (int i = 0; i < 11; i++) {
            y++;
            System.out.println(y);
        }
        System.out.println("Do-While: ");
        int z = 0;
        do {
            z++;
            System.out.println(z);
        } while (z <= 10);

    }
}
