package Condicoes;

public class Ternarios {
    static void main(String[] args) {

        short numeroDeMissao= 1;
        String nivel = (numeroDeMissao >= 10 ) ? "Esse ninja está com mais de 10 missão" : "Esse ninja tem menos de 10 missões";
        System.out.println(nivel);
    }
}
