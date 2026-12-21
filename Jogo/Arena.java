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

    public void listarPersonagens() {
        System.out.println("-----LISTA DE PERSONAGENS-----");
        if (listaPersonagens.isEmpty()) {
            System.out.println("Nenhum personagem cadastrado.");
            return;
        }

        for (int i = 0; i < listaPersonagens.size(); i++) {
            System.out.println(i + ". " + listaPersonagens.get(i).getNome());
        }
    }

    public void excluirPersonagem(int numeroId) {
        if (numeroId < 0 || numeroId >= listaPersonagens.size()) {
            System.out.println("Id de personagem invalido.");
            return;
        }

        System.out.println("O personagem " + listaPersonagens.get(numeroId).getNome() + " foi removido.");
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

    public void editarPersonagem(int id, String novoNome, int novaVida, int novoDano) {
        if (id < 0 || id >= listaPersonagens.size()) {
            System.out.println("Id de personagem invalido.");
            return;
        }

        Personagem p = listaPersonagens.get(id);
        p.setNome(novoNome);
        p.setVidaMaxima(novaVida);
        p.setVida(novaVida);
        p.setDano(novoDano);
        System.out.println("Personagem atualizado!");
    }
}
