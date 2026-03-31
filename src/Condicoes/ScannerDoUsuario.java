package Condicoes;

import java.util.Scanner;

public class ScannerDoUsuario {
    static void main(String[] args) {

        Scanner caixaDeTexto= new Scanner(System.in);


        System.out.println("Escreva aqui o nome do ninja: ");
        String nomeDoNinja = caixaDeTexto.nextLine();
        System.out.println("O nome do ninja é: " + nomeDoNinja);

        System.out.println("Escreva a idade: ");
        int idadeDoNinja= caixaDeTexto.nextInt();
        System.out.println("A idade é: " + idadeDoNinja);

        if (idadeDoNinja >= 18) {
            System.out.println("Maior de idade, já pode beber");
        } else {
            System.out.println("Não pode beber");
        }

        caixaDeTexto.close();
    }
}git branch