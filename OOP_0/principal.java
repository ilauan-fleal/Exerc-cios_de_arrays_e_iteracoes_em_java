package OOP_0;

public class principal{
    public static void main(String[] args) {
        animal Animal = new cachorro("Alpha", 12);
        if(Animal instanceof cachorro){
            cachorro Cachorro = (cachorro) Animal;
            
            System.out.println("Agora o termo 'Cachorro' pertence à classe cachorro.");
            Cachorro.setRaca("vira-lata");
            System.out.println("Raça do cão: " + Cachorro.getRaca());

        }

    }
}