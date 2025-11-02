package basico_classe;

public class Pessoa {
    // ATRIBUTOS DA CLASSE
    boolean acordado = true;
    String comidaFavorita;
    String nome;
    int idade;

    // MÉTODOS DA CLASSE
    public void acordar(){
        this.acordado = true;
    }
    public void dormir(){
        this.acordado = false;
    }

    public void comer(String refeicao){
        if(refeicao == this.comidaFavorita){
            System.out.println("Estou comendo minha comida favorita!");
        } else {
            System.out.println("Estou comendo..");
        }
    }
}
