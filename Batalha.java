import java.util.Scanner;

public class Batalha {
    private Personagem Player1;
    private Personagem Player2;
    private Personagem atacante;
    private Personagem defensor;
    private int decisao;

    Scanner sc = new Scanner(System.in);

    public void executar(Personagem Player1, Personagem Player2) {
        atacante = Player1; // Define o Player 1 como o primeiro a atacar
        defensor = Player2; // Player 2 defende

        while (Player1.estaVivo() && Player2.estaVivo() && decisao != 2) { // Enquanto P1 e P2 estiverem vivos. ou
                                                                           // difente de dois
            System.out.println("Turno do jogador " + atacante.getNome());
            System.out.println(atacante.getVida() + " HP");
            System.out.printf("O que deseja fazer? %n 1- Atacar%n 2- Fugir%n");
            decisao = sc.nextInt();

            switch (decisao) {
                case 1: // Decisao de atacar
                    atacante.atacar(defensor);
                    if(defensor.getVida() == 0){
                        System.out.println(atacante.getNome() + " venceu!");
                    } else {
                        Personagem AtacanteTemporario = atacante; // Vairavel para nao perder o valor de Atacante
                        atacante = defensor;
                        defensor = AtacanteTemporario;
                    }
                    break;
                case 2:
                    System.out.println(atacante.getNome() + " fugiu da batalha.");
                    break;
            }
        }
    }
}
