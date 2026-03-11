// Davi de Assis Lourenço 
// 1261946750 

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b;

        System.out.print("Digite o primeiro número: ");
        a = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        b = sc.nextInt();

        int resto = a % b;

        System.out.println("O resto da divisão é: " + resto);

        sc.close();
    }
}