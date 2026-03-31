package CursoEmVideo2;

public class Caneta {

        String modelo;
        String cor;
        float ponta;
        int carga;
        boolean tampada;
        void status() {
                System.out.println("Uma caneta " + this.cor   + "\n Essa caneta está tampada ? " + this.tampada + " \nQual a onta dessa caneta ? " + this.ponta   );
        }

        void rabiscar() {
                if (this.tampada == true){
                        System.out.println("Como que rabisca tamapada meu fi ? ");
                } else {
                        System.out.println("Estou rabiscando");
                }

        }
        void tampada() {
                this.tampada = true;
        }
        void destampar() {
                this.tampada = false;
        }
}
