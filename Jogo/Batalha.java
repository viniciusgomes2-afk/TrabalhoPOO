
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
        int turno = 1;

        while (atacante.estaVivo() && defensor.estaVivo()) {

            System.out.println("\n====================================");
            System.out.println("             ARENA DE BATALHA");
            System.out.println("====================================");
            System.out.println("                 TURNO " + turno);

            System.out.println("\n[ ATACANTE ]");
            System.out.println(atacante);

            System.out.println("\n[ ADVERSARIO ]");
            System.out.println(defensor);

            System.out.println("\n------------------------------------");
            System.out.println("Vez de: " + atacante.getNome());
            System.out.println("------------------------------------");

            System.out.println("O que deseja fazer?");
            System.out.println("1 - Atacar");
            System.out.println("2 - Fugir");
            System.out.println("------------------------------------");

            int decisao = lerEscolha(sc);

            if (decisao == 2) {
                System.out.println("\n" + atacante.getNome() + " fugiu da batalha.");
                return;
            }

            System.out.println("\n" + atacante.getNome() + " está atacando!");
            atacante.atacar(defensor);

            if (!defensor.estaVivo()) {
                System.out.println("\n====================================");
                System.out.println("             FIM DE BATALHA");
                System.out.println("====================================");
                System.out.println("VENCEDOR: " + atacante.getNome());
                System.out.println("====================================");

                atacante.restaurar();
                defensor.restaurar();
                return;
            }

            Personagem temporario = atacante;
            atacante = defensor;
            defensor = temporario;

            turno++;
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
