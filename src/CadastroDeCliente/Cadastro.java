package CadastroDeCliente;

import java.util.Scanner;

public class Cadastro {
    static void main(String[] args) {
        Cliente cliente1= new Cliente();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Escreva o seu nome");
        cliente1.nome = scanner.nextLine();

        System.out.println("Ëscreva o seu CPF");
        cliente1.cpf = scanner.nextLine();

        System.out.println("Ëscreva o seu Plano (True para ativo, False para inativo");
        cliente1.planoAtivo = scanner.nextLine();

        cliente1.exibirdados();

        scanner.close();
    }
}
