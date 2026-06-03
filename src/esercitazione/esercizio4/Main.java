package esercitazione.esercizio4;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci un numero dal quale fare il conto alla rovescia:");
        int numero = scanner.nextInt();

        if(numero<0) numero= -numero;
        if(numero>20) numero= 20;

        System.out.println("Secondi al lancio:" + numero);

        while (numero > 0){
            if(numero % 2 == 0) System.out.println("[OK]" + numero); else System.out.println("[CHECK]"+ numero);
            if(numero == 10) System.out.println("---SEPARAZIONE STADIO---");
            if(numero == 1) System.out.println("---IGNITION---");
            numero--;
        }
    }
}
