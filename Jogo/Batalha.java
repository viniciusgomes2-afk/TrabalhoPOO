package Jogo;

import java.util.Scanner;
import personagens.Personagem;

public class Batalha {
    private Personagem atacante;
    private Personagem defensor;

    public Batalha(Personagem jogador1, Personagem jogador2) {
        atacante = jogador1;
        defensor = jogador2;
    }

    public void executar(Scanner sc) {
        while (atacante.estaVivo() && defensor.estaVivo()) {
            System.out.println("Turno do jogador " + atacante.getNome());
            System.out.println(atacante.getVida() + "/" + atacante.getVidaMaxima() + " HP");
            System.out.printf("O que deseja fazer? %n1- Atacar%n2- Fugir%n");
            int decisao = lerEscolha(sc);

            if (decisao == 2) {
                System.out.println(atacante.getNome() + " fugiu da batalha.");
                return;
            }

            atacante.atacar(defensor);

            if (!defensor.estaVivo()) {
                System.out.println(atacante.getNome() + " venceu!");
                atacante.restaurar();
                defensor.restaurar();
                return;
            }

            Personagem temporario = atacante;
            atacante = defensor;
            defensor = temporario;
        }
    }

    private int lerEscolha(Scanner sc) {
        while (true) {
            System.out.print("Escolha: ");
            try {
                int escolha = Integer.parseInt(sc.nextLine());
                if (escolha == 1 || escolha == 2) {
                    return escolha;
                }
                System.out.println("Escolha 1 ou 2.");
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas numeros.");
            }
        }
    }
}
