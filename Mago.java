public class Mago extends Personagem{
    private int mana;
    
    public Mago(String nome, int vida, int mana){
        super(nome, vida);
        this.mana = mana;
    }

    public void atacar(Personagem alvo){
        if(mana >= 10){
            System.out.println(getNome() + " usou Bola de fogo!");
            alvo.receberDano(30);
            mana -= 10;
        }
    }

    @Override 
    public void receberDano(int dano){
        super.receberDano(dano);
        System.out.println(getNome() +  " recebeu " + dano + " de dano. \n");
    }
}
