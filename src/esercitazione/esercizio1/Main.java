package esercitazione.esercizio1;

import java.util.Scanner;

public class Main {
    public static boolean stringaPariDispari(String testo) {
        return testo.length() % 2 == 0;
    }

    public static boolean annoBisestile(int anno){
        return (anno % 4 == 0) && (anno % 100 == 0) && (anno % 400 == 0);
    }

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci una parola:");
        String input = scanner.nextLine();
        System.out.println(stringaPariDispari(input));

        System.out.println("Inserisci un anno per sapere se è bisestile");
        int anno = scanner.nextInt();
        System.out.println(annoBisestile(anno));
    }
}
