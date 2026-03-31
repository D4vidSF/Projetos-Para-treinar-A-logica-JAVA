package CursoEmVideo2;

public class Aula02 {
    static void main(String[] args) {
        Caneta c1 = new Caneta();
        c1.cor = "Azul";
        c1.ponta = 0.5f;
        c1.tampada();
        c1.destampar();
        c1.status();
        c1.rabiscar();

        Caneta c2 = new Caneta();
        c2.modelo= "Bic";
        c2.cor= "Vermelha";
        c2.tampada();
        c2.rabiscar();
        c2.status();
    }
}
