package OOP_1;

public class produto{
    
    private String Nomenclatura;
    private double preco;

    //Inicializando o construtor da classe:

    
    public produto(String Nomenclatura, double preco){
        this.setNomenclatura(Nomenclatura);
        this.setPreco(preco);
    }


    //Definição de métodos get e set:

    public void setNomenclatura(String Nomenclatura){
        this.Nomenclatura = Nomenclatura;

    }

    public String getNomenclatura(){
        return Nomenclatura;
    }

    public void setPreco(double preco){
        this.preco = preco;
    }

    public double getPreco(){
        return preco;
    }

    @Override
    public String toString(){
        return "O nome do produto é: " + this.getNomenclatura() + " o seu preço médio é: " + this.getPreco();
    }




}
