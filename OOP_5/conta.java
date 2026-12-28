package OOP_5;


public class conta implements Comparable<conta>{

    private String titular;
    private double saldo;

    //Construtor da classe:


    public conta(String titular, double saldo) {
        this.setTitular(titular);
        this.setSaldo(saldo);
    }

    //Métodos, para inserir e obter dados:

    public void setTitular(String titular){
        this.titular = titular;
    }

    public String getTitular(){
        return titular;
    }

    public void setSaldo(double saldo){
        this.saldo = saldo;

    }


    public double getSaldo(){
        return saldo;
    }

    //Método para comparar os saldos das contas e colocá-los em ordem decrescente!
    
    @Override
    public int compareTo(conta outra){
        if(this.getSaldo() < outra.getSaldo()){
            return 1;
        }else if(this.getSaldo() > outra.getSaldo()){
            return -1;
        }else{
            return 0;
        }

    }

    @Override
    public String toString(){

        return "O nome do titular é: " + this.getTitular() + " e o valor do saldo da sua conta é: " + this.getSaldo();
    }


}