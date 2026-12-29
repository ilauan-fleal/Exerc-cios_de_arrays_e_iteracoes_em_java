package OOP_8;
import java.util.ArrayList;
import java.util.Collections;

public class principal {


    public static void main(String[] args) {
        
        titulo Titulo_1 = new titulo("ALPHA");
        titulo Titulo_2 = new titulo("GAMA");

        
        ArrayList<titulo> NovaLista = new ArrayList<>();
   

        NovaLista.add(Titulo_1);
        NovaLista.add(Titulo_2);
        Collections.sort(NovaLista);
        for(titulo x: NovaLista){
            System.out.println(x);
        }



        
    }


}
