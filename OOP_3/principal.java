package OOP_3;

import java.util.ArrayList;

public class principal{
    public static void main(String[] args){

        ArrayList<String> listagem = new ArrayList<>();
        quadrado Quadrado = new quadrado(27.50);
        quadrado Quadrado_2 = new quadrado(30.50);
        quadrado Quadrado_3 = new quadrado(32.50);
        circulo Circulo = new circulo(4);
        circulo Circulo_1 = new circulo(8);
        circulo Circulo_2 = new circulo(12);
        
        listagem.add("Medida do lado do quadrado 1: " + Quadrado.getLado() + " e sua área é  "  + Quadrado.CalcularArea() + " cm quadrados");
        listagem.add("Medida do lado do quadrado 2: " + Quadrado_2.getLado() + " e sua área é " + Quadrado_2.CalcularArea() + " cm quadrados");
        listagem.add("Medida do lado do quadrado 3: " + Quadrado_3.getLado() + " e sua área é " + Quadrado_3.CalcularArea() + " cm quadrados");
        listagem.add("Medida do raio do círculo 1: " +  Circulo.getRaioDoCirculo() + " e sua área é " + Circulo.CalcularArea() + " cm quadrados"); 
        listagem.add("Medida do raio do círculo 2: " + Circulo_1.getRaioDoCirculo() + " e sua área é " + Circulo_1.CalcularArea() + " cm quadrados");
        listagem.add("Medida do raio do círculo 3: " + Circulo_2.getRaioDoCirculo() + " e sua área é " + Circulo_2.CalcularArea() + " cm quadrados");

        System.out.println("O valor da área do quadrado é: " + Quadrado.CalcularArea() + "cm quadrados.");
        System.out.println("O valor da área do círculo é: "  + Circulo.CalcularArea()  + "cm quadrados.");

        //Laço for, para imprimir os itens da lista:




        for(String x: listagem){
            System.out.println(x);
        }


    }
}