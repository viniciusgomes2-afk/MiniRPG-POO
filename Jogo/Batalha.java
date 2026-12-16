package Jogo;
import java.util.Scanner;

import personagens.Personagem;

public class Batalha {
    private Personagem atacante;
    private Personagem defensor;

    private Scanner sc = new Scanner(System.in);

    public Batalha(Personagem jogador1, Personagem jogador2){
        atacante = jogador1;
        defensor = jogador2;
    }

    public void executar() {
        int decisao = 0;  
        while (atacante.estaVivo() && defensor.estaVivo() && decisao != 2) {// Enquanto P1 e P2 estiverem vivos. ou
                                                            // difente de dois
            System.out.println("Turno do jogador " + atacante.getNome());
            System.out.println(atacante.getVida() + "/" + atacante.getVidaMaxima() + " HP");
            System.out.printf("O que deseja fazer? %n1- Atacar%n2- Fugir%n");
            decisao = sc.nextInt();

            switch (decisao) {
                case 1: // Decisao de atacar
                    atacante.atacar(defensor);
                    if(!defensor.estaVivo()){ //Se o defensor nao estiver vivo
                        System.out.println(atacante.getNome() + " venceu!");
                        defensor.setVida(defensor.getVidaMaxima());
                        atacante.setVida(atacante.getVidaMaxima());

                        break;
                        
                    } else {
                        Personagem atacanteTemporario = atacante; // Variavel para nao perder o valor de Atacante
                        atacante = defensor;
                        defensor = atacanteTemporario;
                    }
                    break;
                case 2:
                    System.out.println(atacante.getNome() + " fugiu da batalha.");
                    break;
            }
        }
    }
}
