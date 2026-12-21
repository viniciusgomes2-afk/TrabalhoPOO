package personagens;

public class Guerreiro extends Personagem {
    private int armadura; // porcentagem de reducao de dano (0 a 100)

    public Guerreiro(String nome, int vida, int dano, int armadura) {
        super(nome, vida, dano);
        this.armadura = limitar(armadura);
    }

    // CORRECAO: armadura fica sempre entre 0 e 100
    private static int limitar(int valor) {
        return Math.max(0, Math.min(100, valor));
    }

    @Override
    public void atacar(Personagem alvo) {
        System.out.println(getNome() + " usou: Corte Duplo!\n");
        alvo.receberDano(getDano());
    }

    @Override
    public void receberDano(int danoRecebido) {
        int danoReduzido = danoRecebido - (danoRecebido * armadura / 100);
        super.receberDano(danoReduzido);
    }

    public void setArmadura(int armadura) {
        this.armadura = limitar(armadura);
    }

    @Override
    public String toString() {
        return "Classe: Guerreiro\nNome: " + getNome() + "\nVida: " + getVida() + "\nDano: " + getDano() + "\nArmadura: " + armadura;
    }
}
