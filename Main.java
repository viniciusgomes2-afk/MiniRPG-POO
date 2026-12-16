public class Main {
    public static void main(String[] args) {
        Guerreiro P1 = new Guerreiro(20, "George", 120);
      
        Arqueiro P2 = new Arqueiro("Link", 90, 50);

        P2.atacar(P1);
    }
    
}
