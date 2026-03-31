package Project;

import java.util.Scanner;

public class main {
    static void main(String[] args) {

        Scanner scanner= new Scanner(System.in);
        System.out.println("Digite o valor da sua conta de luz:");
        double escolhaDoUsuario= scanner.nextDouble();
        double valorComAumento = escolhaDoUsuario - (escolhaDoUsuario * 0.20);
        System.out.printf("O valor original da conta era R$ %.2f. Com o desconto de energia limpa, o valor final é R$ %.2f.",  escolhaDoUsuario, valorComAumento);
        scanner.close();
    }
}
