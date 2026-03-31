package GeradorDeSenhas;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

            // 1. O nosso alfabeto (todas as opções possíveis)
            String caracteresPermitidos = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+";

            // 2. A máquina de sorteio
            Random maquinaDeBingo = new Random();

            // 3. A variável VAZIA que vai guardar a senha montada no final
            String senhaFinal = "";

            // Definimos que a senha terá 8 caracteres
            int tamanhoDaSenha = 8;

            System.out.println("Gerando uma nova senha segura...");

            // 4. O laço que vai rodar 8 vezes para pescar 8 letras
            for (int i = 0; i < tamanhoDaSenha; i++) {

                // Gira o bingo de 0 até 73 (que é o tamanho total da nossa String)
                int numeroSorteado = maquinaDeBingo.nextInt(caracteresPermitidos.length());

                // O carteiro vai lá e pesca a letra que mora no número sorteado
                char letraPescada = caracteresPermitidos.charAt(numeroSorteado);

                // A mágica da concatenação: pegamos a senhaFinal e colamos a nova letra nela
                senhaFinal = senhaFinal + letraPescada;
            }

            // Imprime a senha pronta depois que o laço termina
            System.out.println("Sua senha gerada é: " + senhaFinal);
        }
}

