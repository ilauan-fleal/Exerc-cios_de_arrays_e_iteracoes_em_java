package OOP_3;
import java.lang.Math;

public class circulo implements forma{
    private double raio;    

    public circulo(double raio){
        this.setRaioDoCirculo(raio);

    }

    @Override
    public double CalcularArea(){
        double area = 3.14 * Math.pow(raio,2);
        return area;


    }

    //Elaboração de um método para definir o raio do círculo, e o outro para obtê-lo.

    public void setRaioDoCirculo(double raio){
        this.raio = raio;

    }

    public double getRaioDoCirculo(){
        return raio;
    }

    
};