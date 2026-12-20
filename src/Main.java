package src;
import java.util.Scanner;

import Jogo.Arena;
import Jogo.Batalha;
import personagens.Arqueiro;
import personagens.Guerreiro;
import personagens.Mago;
import personagens.Personagem;

public class Main {
    public static void main(String[] args) {
        int acao = 0;
        Scanner sc = new Scanner(System.in);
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
            System.out.print("Escolha: ");
            acao = sc.nextInt();

            switch (acao) {
                case 1:
                    System.out.printf("Classe do Personagem:%n1 - Guerreiro%n2 - Mago%n3 - Arqueiro%n");
                    System.out.print("Escolha: ");
                    int escolhaClasse = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Vida: ");
                    int vida = sc.nextInt();

                    System.out.print("Dano: ");
                    int dano = sc.nextInt();

                    if (escolhaClasse == 1) {
                        System.out.print("Armadura: ");
                        int armadura = sc.nextInt();

                        Guerreiro guerreiro = new Guerreiro(nome, vida, dano, armadura);
                        arena1.cadastrarPersonagem(guerreiro);

                    } else if (escolhaClasse == 2) {
                        System.out.print("Mana: ");
                        int mana = sc.nextInt();

                        Mago mago = new Mago(nome, vida, dano, mana);
                        arena1.cadastrarPersonagem(mago);

                    } else if (escolhaClasse == 3) {
                        System.out.print("Chance de crítico: ");
                        int chanceCritico = sc.nextInt();

                        Arqueiro arqueiro = new Arqueiro(nome, vida, dano, chanceCritico);
                        arena1.cadastrarPersonagem(arqueiro);

                    } else {
                        System.out.println("Classe inválida!");
                        break;
                    }

                    System.out.println("Personagem cadastrado com sucesso!");
                    break;
                case 2:
                    arena1.listarPersonagens();
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Informe quem deseja buscar: ");
                    String nomeBusca = sc.nextLine();
                    System.out.println(arena1.buscarPorNome(nomeBusca));
                    break;

                case 4:
                    arena1.listarPersonagens();
                    System.out.print("Informe o id do personagem que deseja editar: ");
                    int idEditBusca = sc.nextInt();
                    arena1.editarPersonagem(idEditBusca);
                    break;

                case 5:
                    System.out.print("Informe o id do personagem que deseja excluir: ");
                    int idDelBusca = sc.nextInt();
                    arena1.excluirPersonagem(idDelBusca);
                    break;

                case 6:
                    sc.nextLine();

                    System.out.println("Iniciando Batalha.");
                    arena1.listarPersonagens();

                    System.out.print("Nome do primeiro personagem: ");
                    String nomeP1 = sc.nextLine();

                    System.out.print("Nome do segundo personagem: ");
                    String nomeP2 = sc.nextLine();

                    Personagem p1 = arena1.buscarPorNome(nomeP1);
                    Personagem p2 = arena1.buscarPorNome(nomeP2);

                    if (p1 != null && p2 != null && p1 != p2) { //Se p1 e p2 nao forem null e diferentes um do outro
                        Batalha batalha1 = new Batalha(p1, p2);
                        batalha1.executar();
                    } else {
                        System.out.println("Personagens inválidos!");
                    }
                    break;

                case 7:
                    System.out.println("Saindo...");
                    break;
            }

        }

        // Guerreiro P1 = new Guerreiro("George", 100, 40, 20);

        // Arqueiro P2 = new Arqueiro("Link", 90, 35, 40);

        // Mago P3 = new Mago("Gan", 60, 40, 100);

        // Arena arena1 = new Arena();

        // arena1.cadastrarPersonagem(P1);
        // arena1.cadastrarPersonagem(P2);
        // arena1.cadastrarPersonagem(P3);

        // arena1.listarPersonagens();

        // arena1.excluirPersonagem(0);
        // arena1.listarPersonagens();

        // System.out.println(arena1.buscarPorNome("gan"));

        // arena1.editarPersonagem(1);

        // System.out.println(arena1.buscarPorNome("fall"));
    }

}
