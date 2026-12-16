import java.util.Scanner;

public class Batalha {
    private Personagem player1;
    private Personagem player2;
    private Personagem atacante;
    private Personagem defensor;

    private Scanner sc = new Scanner(System.in);

    public Batalha(Personagem player1, Personagem player2){
        this.player1 = atacante;
        this.player2 = defensor;
    }

    public void executar(Personagem player1, Personagem player2) {
        int decisao = 0;

        while (player1.estaVivo() && player2.estaVivo() && decisao != 2) { // Enquanto P1 e P2 estiverem vivos. ou
                                                                           // difente de dois
            System.out.println("Turno do jogador " + atacante.getNome());
            System.out.println(atacante.getVida() + " HP");
            System.out.printf("O que deseja fazer? %n 1- Atacar%n 2- Fugir%n");
            decisao = sc.nextInt();

            switch (decisao) {
                case 1: // Decisao de atacar
                    atacante.atacar(defensor);
                    if(!defensor.estaVivo()){ //Se o defensor nao estiver vivo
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
