// Davi de Assis Lourenço
// 1261946750

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double salario, salarioNovo;

        System.out.print("Digite o salário atual: ");
        salario = sc.nextDouble();

        salarioNovo = salario + (salario * 0.07);

        System.out.println("O salário com reajuste de 7% é: R$ " + salarioNovo);

        sc.close();
    }
}