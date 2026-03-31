package Condicoes;

public class IfeElse {
    static void main(String[] args) {

        /*Passar o Ninja de nivel de acordo com o N de missão */

        String rank;
        String nome = "Naruto Uzumaki";
        int idade= 10;
        boolean hokage= false;
        short numeroDeMissao= 10;

        if (numeroDeMissao == 10 && idade > 15) {
            System.out.println("Rank: Chunnin");
        } else if (numeroDeMissao >=20){
            System.out.println("Rank: Jounin");
        }else {
            System.out.println("Rank: Gennim");
        }

    }
}
