package OOP_4;

import java.util.ArrayList;

public class principal{
    public static void main(String[] args) {

        //Foram criados três objetos, para a classe!

        contaBancaria conta = new contaBancaria(333333, 1700);
        contaBancaria conta_2 = new contaBancaria(444444, 1800);
        contaBancaria conta_3 = new contaBancaria(555555, 1900);

        ArrayList<contaBancaria> lista = new ArrayList<>();

        lista.add(conta);
        lista.add(conta_2);
        lista.add(conta_3);

        contaBancaria contaDeMaiorSaldo = lista.get(0);
        for(contaBancaria y: lista){
            if(y.getSaldoConta() > contaDeMaiorSaldo.getSaldoConta()){
                contaDeMaiorSaldo = y;
            }


        }
        System.out.println(contaDeMaiorSaldo.toString());
    }
}