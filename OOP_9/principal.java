package OOP_9;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;




public class principal{
    public static void main(String[] args) {
        List<String> listaNomes;

        listaNomes = new ArrayList<>();

        listaNomes.add("Alpha");
        listaNomes.add("Beta");
        listaNomes.add("Gama");
        listaNomes.add("Delta");
     
        System.out.println(listaNomes);

        listaNomes = new LinkedList<>();

        listaNomes.add("Item 1");
        listaNomes.add("Item 2");
        listaNomes.add("Item 3");
        listaNomes.add("Item 4");

        System.out.println(listaNomes);

   

    }
}

