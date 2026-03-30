// Nome: Jonathan Espindola
// Matricula: 1252211620392

import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Digite o lado A: ");
        int a = scanner.nextInt();

        System.out.println("Digite o lado B: ");
        int b = scanner.nextInt();

        System.out.println("Digite o lado C: ");
        int c = scanner.nextInt();

        if (a == b && b == c ) {
            System.out.println("Triângulo Equilátero.");
            } else if (a == b || b == c || a == c) {
                System.out.println("Triângulo Isósceles.");
             } else {
                System.out.println("Triângulo Escaleno.");
            }
                scanner.close();



    }
}
