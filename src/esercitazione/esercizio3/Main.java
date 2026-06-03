package esercitazione.esercizio3;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        while(true){
        System.out.println("Inserisci una parola:");
        String input = scanner.nextLine();
            if (input.equals(":q")) {
                System.out.println("Hai terminato il programma");
                break;
                }
                String nuovaStringa = "";
                for (int i = 0; i < input.length(); i++) {
                    nuovaStringa += input.charAt(i);

                    if (i < input.length() - 1) {
                        nuovaStringa += ",";
                    }
                }
                System.out.println("Risultato: " + nuovaStringa);
        }
    }
}
