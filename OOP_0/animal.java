package OOP_0;

public class animal{

    //Definição dos atributos da classe:
    public animal(String nomenclatura, int idade){
        this.SetNomenclatura(nomenclatura);
        this.SetIdade(idade);
    }

    private String nomenclatura;
    private int idade;

    //Definição de alguns métodos:

    public void SetNomenclatura(String nomenclatura){
        this.nomenclatura = nomenclatura;
    }

    public String getNomenclatura(){
        return nomenclatura;
    }

    public void SetIdade(int idade){
        this.idade = idade;
    }

    public int getIdade(){
        return idade;
    }

    




}