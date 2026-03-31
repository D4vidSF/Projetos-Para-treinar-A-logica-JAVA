package Project;

import java.util.Scanner;

public class ValidacaoDeSenha {
    public static void main(String[] args) {
        String senhaCorreta = "java123";
        Scanner scanner = new Scanner(System.in);
        int qtdeTentativa= 3;
        for (int i = 0; i < qtdeTentativa; i++) {
            System.out.println("Digite a sua senha:");
            String senhaDigitada = scanner.next();
            if(senhaDigitada.equals(senhaCorreta)){
                System.out.println("Senha bem-vindo !!!");
                break;
            } else{
                int tentativasRestantes = qtdeTentativa - (i + 1);

                if (tentativasRestantes > 0) {
                    System.out.println("Senha incorreta. Você tem " + tentativasRestantes + " tentativas restantes.");
                }else{
                    System.out.println("VocË bloqueou a sua senha");
                }
            }
        }
        scanner.close();
    }
}
