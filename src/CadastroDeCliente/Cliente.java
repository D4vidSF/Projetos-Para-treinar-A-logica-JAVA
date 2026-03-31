package CadastroDeCliente;

public class Cliente {
    public String nome;
    public String cpf;
    public String planoAtivo;
    public void exibirdados(){
        System.out.println("Dados digitados: \nNome: " + this.nome + "\n CPF: " + this.cpf + "\n Plano Ativo: " + this.planoAtivo);

    }

}
