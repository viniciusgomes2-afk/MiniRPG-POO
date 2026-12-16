import java.util.Random;
import java.util.random.*;

public class Arqueiro extends Personagem {
    private int chanceCrítico;
    Random sorteio = new Random();

    public Arqueiro(String nome, int vida, int chanceCrítico){
        super(nome, vida);
        this.chanceCrítico = chanceCrítico;
    }
    
    public void atacar(Personagem alvo){
        System.out.println(getNome() + " usou Disparo Preciso!");
        int numeroSorteado = sorteio.nextInt(1,100);
        if(numeroSorteado <= chanceCrítico){
            System.out.println("Ataque Crítico!");
            alvo.receberDano(40);
        } else {
            alvo.receberDano(20);
        }
    }
}
