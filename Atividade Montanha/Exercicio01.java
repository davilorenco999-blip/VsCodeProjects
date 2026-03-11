//Davi de Assis Lourenço
//1261946750

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double a, b;

        System.out.print("Digite o primeiro número: ");
        a = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        b = sc.nextDouble();

        System.out.println("Soma: " + (a + b));
        System.out.println("Subtração: " + (a - b));
        System.out.println("Multiplicação: " + (a * b));
        System.out.println("Divisão: " + (a / b));

        sc.close();
    }
}