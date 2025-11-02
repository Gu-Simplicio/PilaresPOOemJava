package abstração;

// classe abstrata, onde os métodos serão implementados quando herdada
public abstract class PessoaAbstrata {
    // atributos escrito "public" pois vou usar em outra classe
    public String nome; 
    public int idade;

    //construtor, funciona normalmente
    public PessoaAbstrata(String n, int i){
        this.nome = n;
        this.idade = i;
    }

    // método abstrato que deve ser implementado pela subclasse
    public abstract void getDados();
}

// a classe pessoa herda de pessoaAbstrata.
class Pessoa extends PessoaAbstrata{
    // construtor que passa os valores para dentro do construtor de Pessoa
    public Pessoa(String n, int i){
        super(n, i);
    }

    //implementação do método abstrato
    @Override
    public void getDados(){ // insere o mesmo nome, porém agora implementando código dentro
        System.out.println("Nome: " + this.nome);
        System.out.println(("Idade: " + this.idade));
    }
}

