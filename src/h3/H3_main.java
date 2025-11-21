package h3;

public class H3_main {
    public static void main(String[] args) {
        int input = 69;
        int[][] einheiten = {
                { 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 }
        };

        int restgeld = input;
        for (int i = 0; i < einheiten[0].length; i++) {
            int wert = einheiten[0][i];
            if (restgeld >= wert) {
                int anzahl = restgeld / wert;
                einheiten[1][i] = anzahl;
                restgeld = restgeld % wert;
            }
        }

        System.out.println("Betrag: " + input + " Cent");
        for (int i = 0; i < einheiten[0].length; i++) {
            System.out.printf("%5d Cent: %d Stück%n", einheiten[0][i], einheiten[1][i]);
        }

    }
}
