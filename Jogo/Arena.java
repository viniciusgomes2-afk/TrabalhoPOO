package Jogo;

import java.util.ArrayList;

import personagens.Personagem;

public class Arena {
    private ArrayList<Personagem> listaPersonagens = new ArrayList<Personagem>();

    public void cadastrarPersonagem(Personagem personagem) {
        listaPersonagens.add(personagem);
    }

    public int quantidade() {
        return listaPersonagens.size();
    }

    public void listarPersonagens() { // LISTA TODOS OS PERSONAGENS
        System.out.println("-----LISTA DE PERSONAGENS-----");
        if (listaPersonagens.isEmpty()) {
            System.out.println("Nenhum personagem cadastrado.");
            return;
        }
        for (int i = 0; i < listaPersonagens.size(); i++) { //Percorre o arraylist
            System.out.println(i + ". " + listaPersonagens.get(i).getNome());
        }
    }

    // Pede um id valido ao usuario (so aceita ids que existem na lista)
    public int pedirId(String mensagem) {
        return Entrada.lerInteiro(mensagem, 0, listaPersonagens.size() - 1);
    }

    public void excluirPersonagem(int numeroId) { // TIRA UM PERSONAGEM DA LISTA
        System.out.println("O personagem " + listaPersonagens.get(numeroId).getNome() + " foi removido.");
        System.out.println("Consulte a lista de personagens para obter indices atualizados.");
        listaPersonagens.remove(numeroId);
    }

    public Personagem buscarPorNome(String nome) {
        for (int i = 0; i < listaPersonagens.size(); i++) {
            if (listaPersonagens.get(i).getNome().equalsIgnoreCase(nome)) {
                return listaPersonagens.get(i);
            }
        }
        return null;
    }

    public void editarPersonagem(int id) {
        Personagem p = listaPersonagens.get(id);
        System.out.println("Editando o Personagem: " + p.getNome());

        p.setNome(Entrada.lerTexto("Novo nome: "));

        // CORRECAO: antes so mudava a vida maxima; agora muda a vida atual tambem
        int novaVida = Entrada.lerInteiroMinimo("Nova vida: ", 1);
        p.setVidaMaxima(novaVida);
        p.setVida(novaVida);

        p.setDano(Entrada.lerInteiroMinimo("Novo dano: ", 1));
        System.out.println("Personagem atualizado!");
    }
}
