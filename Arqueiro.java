package personagens;

import java.util.Random;

public class Arqueiro extends Personagem {
    private int chanceCritico; // porcentagem (0 a 100)
    private Random sorteio = new Random();

    public Arqueiro(String nome, int vida, int dano, int chanceCritico) {
        super(nome, vida, dano);
        this.chanceCritico = limitar(chanceCritico);
    }

    private static int limitar(int valor) {
        return Math.max(0, Math.min(100, valor));
    }

    @Override
    public void atacar(Personagem alvo) {
        System.out.println(getNome() + " usou: Disparo Preciso!");
        int numeroSorteado = sorteio.nextInt(1, 101);
        if (numeroSorteado <= chanceCritico) {
            System.out.println("Ataque Critico!");
            alvo.receberDano(getDano() * 2);
        } else {
            alvo.receberDano(getDano());
        }
    }

    @Override
    public String toString() {
        return "Classe: Arqueiro\nNome: " + getNome() + "\nVida: " + getVida() + "\nDano: " + getDano() + "\nChance de critico: " + chanceCritico;
    }

    public void setChanceCritico(int chanceCritico) {
        this.chanceCritico = limitar(chanceCritico);
    }
}
