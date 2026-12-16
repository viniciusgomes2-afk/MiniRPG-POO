public class Guerreiro extends Personagem {
    private int armadura;

    public Guerreiro(String nome, int vida, int armadura){
        super(nome, vida);
        this.armadura = armadura;
    }

    @Override 
    public void atacar(Personagem alvo){
        System.out.println(getNome() + " usou Corte Duplo!");
        int dano = 20;
        alvo.receberDano(dano);
    }

    @Override 
    public void receberDano(int dano){
        int danoReduzido = dano - (dano * armadura / 100); 
        super.receberDano(danoReduzido);
    }
}

