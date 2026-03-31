package Desafios;

public class Desafio1 {
    static void main(String[] args) {


        String ninjaNome_1 = "Naruto";
        int ninjaIdade_1 = 13;
        String missaoNome_1 = "Comer 10kg de Lamen";
        char missaoDificuldade_1 = 'B';
        boolean missaoConcluida_1 = false;


        String ninjaNome_2 = "Sasuke";
        int ninjaIdade_2 = 15;
        String missaoNome_2 = "Propagar o Odio";
        char missaoDificuldade_2 = 'A';
        boolean missaoConcluida_2 = false;


        String ninjaNome_3 = "Sakura";
        int ninjaIdade_3 = 14;
        String missaoNome_3 = "Rejeitar o naruto";
        char missaoDificuldade_3 = 'D';
        boolean missaoConcluida_3 = false;


        if (ninjaIdade_1 < 15) {
            if (missaoDificuldade_1 == 'D' || missaoDificuldade_1 == 'C') {
                missaoConcluida_1 = true;
            }
        } else {
            missaoConcluida_1 = true;
        }
        System.out.println("missaoConcluida_1 = " + missaoConcluida_1);


        if (ninjaIdade_2 < 15) {
            if (missaoDificuldade_2 == 'D' || missaoDificuldade_2 == 'C') {
                missaoConcluida_2 = true;
            }
        } else {
            missaoConcluida_2 = true;
        }
        System.out.println("missaoConcluida_2 = " + missaoConcluida_2);


        if (ninjaIdade_3 < 15) {
            if (missaoDificuldade_3 == 'D' || missaoDificuldade_3 == 'C') {
                missaoConcluida_3 = true;
            }
        } else {
            missaoConcluida_3 = true;
        }
        System.out.println("missaoConcluida_3 = " + missaoConcluida_3);


    }

}
