// Davi De Assis Lourenço
// 1261946750


import java.util.Scanner;

public class Exercicio03{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double dolar;
        double cotacao = 4.95;
        double real;

        System.out.print("Digite o valor em dólar: ");
        dolar = sc.nextDouble();

        real = dolar * cotacao;

        System.out.println("O valor convertido em reais é: R$ " + real);

        sc.close();
    }
}