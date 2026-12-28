package OOP_3;

public class quadrado implements forma{


    private double lado;

    //Definição de construtor para a classe:

    public quadrado(double lado){
        this.setLado(lado);
    }
    
    @Override
    
    public double CalcularArea(){
        double area = lado * lado;
        return area;
    }

    public void setLado(double lado){
        this.lado = lado;

    }

    public double getLado(){
        return lado;
    }






}