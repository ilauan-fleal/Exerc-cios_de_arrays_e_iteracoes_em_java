
package OOP_6;

import java.util.HashMap;
import java.util.Map;

//Estrutura hashing simples em Java:

public class FuncaoHash{
    public static void main(String[] args){
        Map<String, Integer> EstruturaHashMap = new HashMap<>();
        EstruturaHashMap.put("Alpha", 1);
        EstruturaHashMap.put("Gama", 2);
        EstruturaHashMap.put("Beta", 3);
        int indice = EstruturaHashMap.get("Alpha");
        System.out.println("Valor da chave Alpha " + indice);
        for(String chave: EstruturaHashMap.keySet()){
            System.out.println("Chave " + chave);
            System.out.println("Valor correspondente: " + EstruturaHashMap.get(chave));

        }

        };
    }
