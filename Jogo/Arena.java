package Jogo;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import personagens.Personagem;

public class Arena {
    private ArrayList<Personagem> listaPersonagens = new ArrayList<Personagem>();
    Scanner sc = new Scanner(System.in);

    public void cadastrarPersonagem(Personagem personagem) {
        listaPersonagens.add(personagem);
    }

    public void listarPersonagens() { // LISTA TODOS OS PERSONAGENS
        System.out.println("-----LISTA DE PERSONAGENS-----");
        for (int i = 0; i < listaPersonagens.size(); i++) {
            System.out.println(i + ". " + listaPersonagens.get(i).getNome());
        }
    }

    public void excluirPersonagem(int numeroId) { // TIRA UM PERSONAGEM DA LISTA
        System.out.println("O personagem " + listaPersonagens.get(numeroId).getNome() + " foi removido.");
        System.out.println("Consulte a lista de personagens para obter indices atualizados.");
        listaPersonagens.remove(numeroId);
    }

    public Personagem buscarPorNome(String nome) {
        for (int i = 0; i < listaPersonagens.size(); i++) {
            if (listaPersonagens.get(i).getNome().equalsIgnoreCase(nome)) { // Se o nome do indice for igual o nome de
                                                                            // busca
                return listaPersonagens.get(i);
            }
        }
        return null;
    }

    public void editarPersonagem(int id){
        System.out.println("Editando o Personagem: " + listaPersonagens.get(id).getNome());
        String novoNome = null;
        boolean condicao = false;

        // Nome: repete ate o usuario digitar algo que nao seja vazio
        while(!condicao){
            System.out.print("Novo nome: ");
            novoNome = sc.nextLine();
            if(novoNome.isBlank()){
                System.out.println("O nome nao pode ser vazio!");
            } else {
                condicao = true;
            }
        }
        listaPersonagens.get(id).setNome(novoNome);

        // Vida e dano: usam o metodo auxiliar, que repete ate receber um inteiro maior que zero
        int novaVida = lerInteiroPositivo("Nova vida: ");
        listaPersonagens.get(id).setVidaMaxima(novaVida);

        int novoDano = lerInteiroPositivo("Novo dano: ");
        listaPersonagens.get(id).setDano(novoDano);
    }

    public int lerInteiroPositivo(String mensagem){
        boolean valido = false;
        int valor = 0;

        while(!valido){
            try{
                System.out.print(mensagem);
                valor = sc.nextInt();
                sc.nextLine();
                if(valor > 0){
                    valido = true;
                } else {
                    System.out.println("O valor precisa ser maior que zero.");
                }
            } catch (InputMismatchException e){
                System.out.println("Digite apenas numeros inteiros.");
                sc.nextLine(); 
            }
        }
        return valor;
    }
}