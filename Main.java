public class Main {
    public static void main(String[] args) {
        Guerreiro P1 = new Guerreiro("George", 100, 40, 20);
      
        Arqueiro P2 = new Arqueiro("Link", 90, 35, 40);

        Mago P3 = new Mago("Gan", 60, 40, 100);

        Arena arena1 = new Arena();
        
        arena1.cadastrarPersonagem(P1);
        arena1.cadastrarPersonagem(P2);
        arena1.cadastrarPersonagem(P3);

        arena1.listarPersonagens();

        arena1.excluirPersonagem(0);
        arena1.listarPersonagens();
    }
    
}
