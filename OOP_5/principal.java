package OOP_5;

import java.util.ArrayList;

import java.util.Collections;


public class principal{
    public static void main(String[] args) {
        conta contaBancaria_1 = new conta("Alpha", 1980.00);
        conta contaBancaria_2 = new conta("Beta", 2000.00);
        conta contaBancaria_3 = new conta("Gama", 3000.00);
        
        ArrayList<conta> listaContas = new ArrayList<>();
        
        listaContas.add(contaBancaria_1);
        listaContas.add(contaBancaria_2);
        listaContas.add(contaBancaria_3);

        System.out.println("Exibição ordenada, de acordo com o valor do saldo:\n");
        Collections.sort(listaContas);
        for(conta x: listaContas){
            System.out.println(x);
        }
        
        
    }
}