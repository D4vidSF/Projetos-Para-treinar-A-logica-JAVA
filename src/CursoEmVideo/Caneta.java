package CursoEmVideo;

public class Caneta {

        public String modelo;
        public String cor;
        private float ponta;
        protected int carga;
        protected boolean tampada;
        public void status() {
                System.out.println("Uma caneta " + this.cor   + "\n Essa caneta está tampada ? " + this.tampada + " \nQual a onta dessa caneta ? " + this.ponta   );
        }

        plublic void rabiscar() {
                if (this.tampada == true){
                        System.out.println("Como que rabisca tamapada meu fi ? ");
                } else {
                        System.out.println("Estou rabiscando");
                }

        }
        protected void tampada() {
                this.tampada = true;
        }
        protected void destampar() {
                this.tampada = false;
        }
}
