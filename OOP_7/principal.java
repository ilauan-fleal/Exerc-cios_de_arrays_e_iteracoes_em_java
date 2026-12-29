package OOP_7;

import java.util.ArrayList;
import java.util.Collections;

public class principal{
    public static void main (String[] args){
        ArrayList<Integer> listagem = new ArrayList<>();
        listagem.add(12);
        listagem.add(8);
        listagem.add(6);
        listagem.add(5);
        listagem.add(4);
        Collections.sort(listagem);
        System.out.println("Exibição ordenada os inteiros:\n");
        for(Integer x: listagem){
            System.out.println(x);
        }


    }
}