package OOP_0;

public class cachorro extends animal{

    //Definição dos atributos da classe:

    private String raca_canina;

    public cachorro(String nomenclatura, int idade){
        super(nomenclatura,idade);
    }
    
    

    //Métodos, para inserção e obtenção de dados:


    public void setRaca(String raca_canina){
        this.raca_canina = raca_canina;
        
    }

    public String getRaca(){
        return raca_canina;
    }

  




};