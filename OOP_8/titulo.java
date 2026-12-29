package OOP_8;



public class titulo implements Comparable<titulo>{

    //Definição de atributo para a classe:

    private String nomenclatura;

    public titulo(String nomenclatura){
        this.setNomenclatura(nomenclatura);

    }

    //Métodos getter() e setter():

    public void setNomenclatura(String nomenclatura){
        this.nomenclatura = nomenclatura;

    }


    public String getNomenclatura(){
        return nomenclatura;
    }

    @Override
    
    //Estruturando os elementos do array de acordo com o comprimento do nome, em ordem crescente:

    public int compareTo(titulo outroTitulo){
        if(this.getNomenclatura().length() < outroTitulo.getNomenclatura().length()){
            return -1;
        }else if(this.getNomenclatura().length() > outroTitulo.getNomenclatura().length()){
            return 1;
        }else{
            return 0;
        }

    }

    @Override
    public String toString(){
        return "O nome do título é: " + this.getNomenclatura() + " e o seu comprimento é: " + this.getNomenclatura().length();
    }


}