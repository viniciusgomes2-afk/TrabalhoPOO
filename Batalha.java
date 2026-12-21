package Jogo;

import personagens.Personagem;

public class Batalha {
    private Personagem atacante;
    private Personagem defensor;

    public Batalha(Personagem jogador1, Personagem jogador2) {
        atacante = jogador1;
        defensor = jogador2;
    }

    public void executar() {
        while (atacante.estaVivo() && defensor.estaVivo()) {
            System.out.println("Turno do jogador " + atacante.getNome());
            System.out.println(atacante.getVida() + "/" + atacante.getVidaMaxima() + " HP");
            System.out.printf("O que deseja fazer? %n1- Atacar%n2- Fugir%n");
            int decisao = Entrada.lerInteiro("Escolha: ", 1, 2);

            if (decisao == 2) {
                System.out.println(atacante.getNome() + " fugiu da batalha.");
                return;
            }

            atacante.atacar(defensor);

            if (!defensor.estaVivo()) {
                System.out.println(atacante.getNome() + " venceu!");
                // Os dois voltam ao estado inicial (vida e, no caso do mago, mana)
                atacante.restaurar();
                defensor.restaurar();
                return; // CORRECAO: antes so dava break no switch e a batalha nunca acabava
            }

            // Troca os papeis: quem defendeu agora ataca
            Personagem temporario = atacante;
            atacante = defensor;
            defensor = temporario;
        }
    }
}
