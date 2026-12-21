package src;

import Jogo.Arena;
import Jogo.Batalha;
import Jogo.Entrada;
import personagens.Arqueiro;
import personagens.Guerreiro;
import personagens.Mago;
import personagens.Personagem;

public class Main {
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
            acao = Entrada.lerInteiro("Escolha: ", 1, 7); // CORRECAO: texto no menu nao derruba mais o programa

            switch (acao) {
                case 1:
                    System.out.printf("Classe do Personagem:%n1 - Guerreiro%n2 - Mago%n3 - Arqueiro%n");
                    int escolhaClasse = Entrada.lerInteiro("Escolha: ", 1, 3);

                    String nome = Entrada.lerTexto("Nome: ");
                    int vida = Entrada.lerInteiroMinimo("Vida: ", 1);
                    int dano = Entrada.lerInteiroMinimo("Dano: ", 1);

                    if (escolhaClasse == 1) {
                        int armadura = Entrada.lerInteiro("Armadura (0 a 100): ", 0, 100);
                        arena1.cadastrarPersonagem(new Guerreiro(nome, vida, dano, armadura));
                    } else if (escolhaClasse == 2) {
                        int mana = Entrada.lerInteiroMinimo("Mana: ", 0);
                        arena1.cadastrarPersonagem(new Mago(nome, vida, dano, mana));
                    } else {
                        int chanceCritico = Entrada.lerInteiro("Chance de critico (0 a 100): ", 0, 100);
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
                    String nomeBusca = Entrada.lerTexto("Informe o nome do personagem que deseja consultar: ");
                    Personagem encontrado = arena1.buscarPorNome(nomeBusca);
                    if (encontrado == null) { // CORRECAO: antes imprimia "null"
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
                    arena1.editarPersonagem(arena1.pedirId("Informe o id do personagem que deseja editar: "));
                    break;

                case 5:
                    arena1.listarPersonagens();
                    if (arena1.quantidade() == 0) {
                        break;
                    }
                    arena1.excluirPersonagem(arena1.pedirId("Informe o id do personagem que deseja excluir: "));
                    break;

                case 6:
                    if (arena1.quantidade() < 2) {
                        System.out.println("Cadastre pelo menos 2 personagens para batalhar.");
                        break;
                    }
                    System.out.println("Iniciando Batalha.");
                    arena1.listarPersonagens();

                    String nomeP1 = Entrada.lerTexto("Nome do primeiro personagem: ");
                    String nomeP2 = Entrada.lerTexto("Nome do segundo personagem: ");

                    Personagem p1 = arena1.buscarPorNome(nomeP1);
                    Personagem p2 = arena1.buscarPorNome(nomeP2);

                    if (p1 != null && p2 != null && p1 != p2) {
                        new Batalha(p1, p2).executar();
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
}
