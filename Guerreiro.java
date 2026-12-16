public class Guerreiro extends Personagem {
    private int armadura;

    public Guerreiro(String nome, int vida, int dano, int armadura){
        super(nome, vida, dano);
        this.armadura = armadura;
    }

    @Override 
    public void atacar(Personagem alvo){
        System.out.println(getNome() + " usou: Corte Duplo!\n");
        alvo.receberDano(getDano());
    }

    @Override 
   public void receberDano(int danoRecebido){
        int danoReduzido = danoRecebido - (danoRecebido * armadura / 100); 
        super.receberDano(danoReduzido);
    }

    public void setArmadura(int armadura) {
        this.armadura = armadura;
    }

     @Override 
    public String toString(){
        return "Classe: Guerreiro\nNome: " + getNome() + "\nVida: " + getVida()  + "\nDano: " + getDano() + "\nArmadura: " + armadura;
    }

}

