package src;

import java.util.Scanner;
import Jogo.Arena;
import Jogo.Batalha;
import personagens.Arqueiro;
import personagens.Guerreiro;
import personagens.Mago;
import personagens.Personagem;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int acao = 0;
        Arena arena1 = new Arena();

        while (acao != 7) {
            System.out.println("------MENU------");
            System.out.println("1 - Criar Personagem");
            System.out.println("2 - Listar Personagens");
            System.out.println("3 - Consultar Personagem");
            System.out.println("4 - Editar Personagem");
            System.out.println("5 - Excluir Personagem");
            System.out.println("6 - Iniciar Batalha");
            System.out.println("7 - Sair");
            acao = lerInteiro("Escolha: ", 1, 7);

            switch (acao) {
                case 1:
                    System.out.printf("Classe do Personagem:%n1 - Guerreiro%n2 - Mago%n3 - Arqueiro%n");
                    int escolhaClasse = lerInteiro("Escolha: ", 1, 3);

                    String nome = lerTexto("Nome: ");
                    int vida = lerInteiro("Vida: ", 1, Integer.MAX_VALUE);
                    int dano = lerInteiro("Dano: ", 1, Integer.MAX_VALUE);

                    if (escolhaClasse == 1) {
                        int armadura = lerInteiro("Armadura (0 a 100): ", 0, 100);
                        arena1.cadastrarPersonagem(new Guerreiro(nome, vida, dano, armadura));
                    } else if (escolhaClasse == 2) {
                        int mana = lerInteiro("Mana: ", 0, Integer.MAX_VALUE);
                        arena1.cadastrarPersonagem(new Mago(nome, vida, dano, mana));
                    } else {
                        int chanceCritico = lerInteiro("Chance de critico (0 a 100): ", 0, 100);
                        arena1.cadastrarPersonagem(new Arqueiro(nome, vida, dano, chanceCritico));
                    }

                    System.out.println("Personagem cadastrado com sucesso!");
                    break;

                case 2:
                    arena1.listarPersonagens();
                    break;

                case 3:
                    arena1.listarPersonagens();
                    if (arena1.quantidade() == 0) {
                        break;
                    }
                    String nomeBusca = lerTexto("Informe o nome do personagem que deseja consultar: ");
                    Personagem encontrado = arena1.buscarPorNome(nomeBusca);
                    if (encontrado == null) {
                        System.out.println("Personagem nao encontrado.");
                    } else {
                        System.out.println(encontrado);
                    }
                    break;

                case 4:
                    arena1.listarPersonagens();
                    if (arena1.quantidade() == 0) {
                        break;
                    }
                    int idEditar = lerInteiro("Informe o id do personagem que deseja editar: ", 0, arena1.quantidade() - 1);
                    String novoNome = lerTexto("Novo nome: ");
                    int novaVida = lerInteiro("Nova vida: ", 1, Integer.MAX_VALUE);
                    int novoDano = lerInteiro("Novo dano: ", 1, Integer.MAX_VALUE);
                    arena1.editarPersonagem(idEditar, novoNome, novaVida, novoDano);
                    break;

                case 5:
                    arena1.listarPersonagens();
                    if (arena1.quantidade() == 0) {
                        break;
                    }
                    int idExcluir = lerInteiro("Informe o id do personagem que deseja excluir: ", 0, arena1.quantidade() - 1);
                    arena1.excluirPersonagem(idExcluir);
                    break;

                case 6:
                    if (arena1.quantidade() < 2) {
                        System.out.println("Cadastre pelo menos 2 personagens para batalhar.");
                        break;
                    }
                    System.out.println("Iniciando Batalha.");
                    arena1.listarPersonagens();

                    String nomeP1 = lerTexto("Nome do primeiro personagem: ");
                    String nomeP2 = lerTexto("Nome do segundo personagem: ");

                    Personagem p1 = arena1.buscarPorNome(nomeP1);
                    Personagem p2 = arena1.buscarPorNome(nomeP2);

                    if (p1 != null && p2 != null && p1 != p2) {
                        new Batalha(p1, p2).executar(sc);
                    } else {
                        System.out.println("Personagens invalidos!");
                    }
                    break;

                case 7:
                    System.out.println("Saindo...");
                    break;
            }
        }
    }

    private static int lerInteiro(String mensagem, int min, int max) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = Integer.parseInt(sc.nextLine());
                if (valor >= min && valor <= max) {
                    return valor;
                }
                //Erros
                if (max == Integer.MAX_VALUE) { //2.147.483.647
                    System.out.println("Digite um numero maior ou igual a " + min + ".");
                } else {
                    System.out.println("Digite um numero entre " + min + " e " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas numeros inteiros.");
            }
        }
    }

    private static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) {  //Verifica se o texto é vazio
                return texto;
            }
            System.out.println("O texto nao pode ficar vazio.");
        }
    }
}
