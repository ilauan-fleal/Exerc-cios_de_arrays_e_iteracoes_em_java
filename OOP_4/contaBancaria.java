package OOP_4;

public class contaBancaria{

    private int NumeroConta;
    private double saldoConta;

    //Inicializando o construtor da classe:

    public contaBancaria(int NumeroConta, double saldoConta){

        this.setNumeroConta(NumeroConta);
        this.setSaldo(saldoConta);

    }


    public void setNumeroConta(int NumeroConta){
        this.NumeroConta = NumeroConta;

    }

    public int getNumeroConta(){
        return NumeroConta;
    }

    public void setSaldo(double saldoConta){
        this.saldoConta = saldoConta;
    }

    public double getSaldoConta(){
        return saldoConta;
    }

    //Método para sobrescrever:
    
    @Override

    public String toString(){
        return "O valor da conta de maior saldo é de: R$ " + getSaldoConta() + " e o seu número é: " + getNumeroConta();

    }


};