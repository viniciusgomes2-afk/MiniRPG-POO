public class Main {
    public static void main(String[] args) {
        Guerreiro P1 = new Guerreiro("George", 100, 40, 20);
      
        Arqueiro P2 = new Arqueiro("Link", 90, 35, 40);

        Batalha batalha = new Batalha(P1, P2);

        batalha.executar();

        
    }
    
}
