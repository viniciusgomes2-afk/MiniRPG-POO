public class Guerreiro extends Personagem {
    private int armadura;

    public Guerreiro(int armadura, String nome, int vida){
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
        System.out.println(getNome() + " recebeu " + danoReduzido + " de dano. \n");
    }
}

