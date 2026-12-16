import java.util.Random;

public class Arqueiro extends Personagem {
    private int chanceCritico;
    private Random sorteio = new Random();

    public Arqueiro(String nome, int vida, int chanceCrítico){
        super(nome, vida);
        this.chanceCritico = chanceCrítico;
    }
    
    @Override
    public void atacar(Personagem alvo){
        System.out.println(getNome() + " usou Disparo Preciso!");
        int numeroSorteado = sorteio.nextInt(1,101);
        if(numeroSorteado <= chanceCritico){
            System.out.println("Ataque Crítico!");
            alvo.receberDano(40);
        } else {
            alvo.receberDano(20);
        }
    }
}
