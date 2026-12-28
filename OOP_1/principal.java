package OOP_1;

import java.util.ArrayList;

public class principal{
    public static void main(String[] args) {
        produto item = new produto("Alpha", 25.50);
        produto item_2 = new produto("Beta", 30.00);
        produto item_3 = new produto("Gama", 50.00);
        
        ArrayList<produto> Produtos = new ArrayList<>();

        //Agregando os itens:

        Produtos.add(item);
        Produtos.add(item_2);
        Produtos.add(item_3);

        for(produto x: Produtos){
            System.out.println(x.toString());
            if(x instanceof produto v){
                System.out.println("Repetindo informação -> O nome do produto é: " + v.getNomenclatura());

            }

        }
        

    }
}