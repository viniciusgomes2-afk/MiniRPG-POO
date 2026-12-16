public abstract class Personagem {
    private String nome;
    private int vida;


    public Personagem(String nome, int vida){
        this.nome = nome;
        this.vida = vida;
    }

    //Obrigo a todas as classes filhas de personagem terem um atacar exclusivo
    public abstract void atacar(Personagem alvo);
    public void receberDano(int dano){
        vida -= dano;
        System.out.println(getNome() + " recebeu " + dano + " de dano.");
        if(vida < 0){ //Vida nao ficar negativa
            vida = 0;
        }
    }

    public boolean estaVivo(){
        return vida > 0;
    }

    public String getNome(){
        return nome;
    }

    @Override 
    public String toString(){
        return "Nome: " + getNome() + "\n Vida: " +  vida;
    }
}
