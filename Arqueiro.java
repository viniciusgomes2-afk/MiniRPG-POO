import java.util.Random;

public class Arqueiro extends Personagem {
    private int chanceCritico;
    private Random sorteio = new Random();

    public Arqueiro(String nome, int vida, int dano, int chanceCritico){
        super(nome, vida, dano);
        this.chanceCritico = chanceCritico;
    }
    
    @Override
    public void atacar(Personagem alvo){
        System.out.println(getNome() + " usou: Disparo Preciso!");
        int numeroSorteado = sorteio.nextInt(1,101);
        if(numeroSorteado <= chanceCritico){
            System.out.println("Ataque Crítico!");
            alvo.receberDano(getDano()*2);
        } else {
            alvo.receberDano(getDano());
        }
    }

     @Override 
    public String toString(){
        return "Classe: Arqueiro\nNome: " + getNome() + "\nVida: " + getVida()  + "\nDano: " + getDano() + "\nChance de crítico: " + chanceCritico;
    }

     public void setChanceCritico(int chanceCritico) {
         this.chanceCritico = chanceCritico;
     }

    
}
