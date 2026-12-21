package personagens;

public class Mago extends Personagem {
    private int mana;
    private int manaInicial;

    public Mago(String nome, int vida, int dano, int mana) {
        super(nome, vida, dano);
        this.mana = mana;
        this.manaInicial = mana;
    }

    @Override
    public void atacar(Personagem alvo) {
        if (mana >= 10) {
            System.out.println(getNome() + " usou: Bola de fogo!");
            alvo.receberDano(getDano());
            mana -= 10;
        } else {
            System.out.println(getNome() + " usou: Bola de fogo! (ataque enfraquecido)");
            alvo.receberDano(getDano() / 2);
        }
    }

    // CORRECAO: depois da batalha o mago tambem recupera a mana
    @Override
    public void restaurar() {
        super.restaurar();
        mana = manaInicial;
    }

    public void setMana(int mana) {
        this.mana = mana;
        this.manaInicial = mana;
    }

    @Override
    public String toString() {
        return "Classe: Mago\nNome: " + getNome() + "\nVida: " + getVida() + "\nDano: " + getDano() + "\nMana: " + mana;
    }
}
