package polimorfismo;
// importa o tipo pessoaAbstrata de abstração, para criarmos classes que herdam dela 
import abstração.PessoaAbstrata;

// essa classe vai ter variáveis do tipo das classes criadas
public class Multidao {
    public static void main(String[] args) {
        // instância variáveis dos tipos que herdaram PessoaAbstrata
        Estudante pessoa1 = new Estudante("Gustavo", 17, "Informática para Internet");
        Funcionario pessoa2 = new Funcionario("Gustavo Adulto", 30, "Dev Sênior");

        // mostra dados diferentes, pois cada um tem atributos diferentes
        System.out.println("Dados do estudante:");
        pessoa1.getDados();
        System.out.println("Dados do tipo funcionário:");
        pessoa2.getDados();
    }    
}

class Estudante extends PessoaAbstrata{
    //atributo próprio de Estudante
    String curso;
    
    // construtor que passa os mesmos valores da classe PessoaAbstrata..
    public Estudante(String nome, int idade, String c){
        super(nome, idade);
        this.curso = c;
    }

    // implementa a função getDados, mostrando os dados dessa classe 
    @Override
    public void getDados(){
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Curso: " + this.curso);
        System.out.println("|----------------------------|");
    }
}

class Funcionario extends PessoaAbstrata{
    String funcao;

    //construtor que passa os mesmos valores da classe PessoaAbstrata..
    public Funcionario(String nome, int idade, String f){
        super(nome, idade);
        this.funcao = f;
    }

    // implementa a função getDados, mostrando os dados dessa classe 
    @Override
    public void getDados(){
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Função: " + this.funcao);
        System.out.println("|----------------------------|");
    }
}