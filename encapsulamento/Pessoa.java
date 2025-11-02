package encapsulamento;

public class Pessoa {
    // atributos públicos
    String nome;
    int idade;
    // atributos privados
    private String cpf; // este atributo não pode ser acessado por qualquer um

    // inicia a classe, passando os dados dos atributos, aqui o cpf pode ser inicializada através dos atributos da função
    public Pessoa(String n, int i, String c){
        this.nome = n;
        this.idade = i;
        this.cpf = c;
    }

    //MÉTODOS SETTERS, servem para alterar valores da classe
    public void setNome(String n){
        this.nome = n;
        System.out.println("Nome alterado para " + n);
    }
    public void setIdade(int i){
        this.idade = i;
        System.out.println("Idade alterada para " + i);
    }
    public void setCPF(String c){
        this.cpf = c;
        System.out.println("Nome alterado para " + c);
    }

    // método getter que retorna o CPF, é assim que acessamos dados privados
    public String getCPF(){
        return this.cpf;
    }

}
