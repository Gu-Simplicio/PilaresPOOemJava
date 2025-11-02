package heranca;
import encapsulamento.Pessoa;

//classe de um usuário de um banco, que também possui os atributos e métodos de Pessoa
public class UsuarioBanco extends Pessoa{
    private double salario;

    // construtor, que recebe os dados de ambas as classes
    public UsuarioBanco(String n, int i, String c, double s){
        super(n, i, c); // chama o construtor de Pessoa, passando os dados necessários
        this.salario = this.setSalario(s); // altera o salário através do método setSalario
    }

    // método getter apenas do atributo que não tem em Pessoa
    public double getSalario(){
        return salario;
    }

    //método setter apenas do atributo da classe UsuarioBanco
    public double setSalario(double s){
        if(s > 1500){ // checa se o salário é pelo menos mínimo 
            this.salario = s;
            System.out.println("Salário alterado para " + this.salario);
        } else {
            System.err.println("Não é nem mínimo? Não vai poder alterar não");
        }

        return s; // retorna o salário atual
    }
}