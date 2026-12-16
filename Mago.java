public class Mago extends Personagem{
    private int mana;
    
    public Mago(String nome, int vida, int dano, int mana){
        super(nome, vida, dano);
        this.mana = mana;
    }

    @Override
    public void atacar(Personagem alvo){
        if(mana >= 10){
            System.out.println(getNome() + " usou: Bola de fogo!");
            alvo.receberDano(getDano());
            mana -= 10;
        } else {
            System.out.println(getNome() + " usou: Bola de fogo! (ataque enfraquecido)");
            alvo.receberDano(getDano()/2);
        }
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

     @Override 
    public String toString(){
        return "Classe: Mago\nNome: " + getNome() + "\nVida: " + getVida() + "\nDano: " + getDano() +  "\nMana: " + mana;
    }

    
}
