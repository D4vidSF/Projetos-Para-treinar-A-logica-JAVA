package Condicoes;
import java.util.Scanner;

public class EstudoSwitchCase {
    static void main(String[] args) {

        Scanner scanner= new Scanner(System.in);

        System.out.println("Escolha um personagem: ");
        System.out.println("1 - Naruto Uzumaki");
        System.out.println("2 - Sasuke Uchiha");
        System.out.println("3 - Itachi Uchiha");

        int escolhaDoUsuario= scanner.nextInt();
        System.out.println("Você digitou o numero: " + escolhaDoUsuario);

        switch (escolhaDoUsuario) {

            case 1:
                System.out.println("Usuario escolheu o Naruto Uzumaki");
                break;

            case 2:
                System.out.println("Usuario escolheu o Sasuke Uchiha");
                break;

            case 3:
                System.out.println("Usuario escolheu o Itachi Uchiha");
                break;

            default:
                System.out.println(" Você é burro ? Por acaso tem essa opção aqui ?");
        }

        scanner.close();

    }
}
