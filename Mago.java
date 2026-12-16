public class Mago extends Personagem{
    private int mana;
    
    public Mago(String nome, int vida, int mana){
        super(nome, vida);
        this.mana = mana;
    }

    @Override
    public void atacar(Personagem alvo){
        if(mana >= 10){
            System.out.println(getNome() + " usou Bola de fogo!");
            alvo.receberDano(30);
            mana -= 10;
        } else {
            System.out.println(getNome() + " usou Bola de fogo! (ataque enfraquecido)");
            alvo.receberDano(10);
        }
    }
}
