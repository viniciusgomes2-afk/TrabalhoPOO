package personagens;

public abstract class Personagem {
    private String nome;
    private int vida;
    private int dano;
    private int vidaMaxima;

    public Personagem(String nome, int vida, int dano) {
        this.nome = nome;
        this.vida = vida;
        this.dano = dano;
        vidaMaxima = vida;
    }

    // Obriga todas as classes filhas de Personagem a terem um atacar exclusivo
    public abstract void atacar(Personagem alvo);

    public void receberDano(int danoRecebido) {
        if (danoRecebido < 0) { // CORRECAO: dano negativo curava o personagem
            danoRecebido = 0;
        }
        vida -= danoRecebido;
        System.out.println(getNome() + " sofreu " + danoRecebido + " de dano!\n");
        if (vida < 0) { // Vida nao ficar negativa
            vida = 0;
        }
    }

    // Volta o personagem ao estado inicial (as classes filhas podem estender)
    public void restaurar() {
        vida = vidaMaxima;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public String getNome() {
        return nome;
    }

    public int getDano() {
        return dano;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    @Override
    public String toString() {
        return "Nome: " + getNome() + "\nVida: " + vida;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public void setDano(int dano) {
        this.dano = dano;
    }

    public void setVidaMaxima(int vidaMaxima) {
        this.vidaMaxima = vidaMaxima;
    }
}
