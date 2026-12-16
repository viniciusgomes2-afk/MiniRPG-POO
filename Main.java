import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int acao;
        Scanner sc = new Scanner(System.in);

        //System.out.println("------MINI RPG------");
        //System.out.println("1 - Criar Personagem");
        //System.out.println("2 - Listar Personagens");
        //System.out.println("3 - Consultar Personagem");
        //System.out.println("4 - Editar Personagem");
        //System.out.println("5 - Excluir Personagem");
        //System.out.println("6 -  Iniciar Batalha");
        //acao = sc.nextInt();
        
        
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

        System.out.println(arena1.buscarPorNome("gan"));

        arena1.editarPersonagem(1);

        System.out.println(arena1.buscarPorNome("fall"));
    }
    
}
