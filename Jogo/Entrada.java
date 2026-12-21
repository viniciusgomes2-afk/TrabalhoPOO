package Jogo;

import java.util.Scanner;

// Classe auxiliar: UM unico Scanner para o programa inteiro.
// Toda leitura do teclado passa por aqui, entao nenhuma entrada invalida derruba o jogo.
public class Entrada {
    private static final Scanner sc = new Scanner(System.in);

    // Le um inteiro entre min e max (inclusive). Repete ate o usuario digitar certo.
    public static int lerInteiro(String mensagem, int min, int max) {
        while (true) {
            System.out.print(mensagem);
            String linha = sc.nextLine().trim();
            try {
                int valor = Integer.parseInt(linha);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                if (max == Integer.MAX_VALUE) {
                    System.out.println("O valor precisa ser maior ou igual a " + min + ".");
                } else {
                    System.out.println("Digite um numero entre " + min + " e " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas numeros inteiros.");
            }
        }
    }

    // Le um inteiro com apenas um minimo (sem limite superior).
    public static int lerInteiroMinimo(String mensagem, int min) {
        return lerInteiro(mensagem, min, Integer.MAX_VALUE);
    }

    // Le um texto que nao pode ser vazio.
    public static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = sc.nextLine();
            if (!texto.isBlank()) {
                return texto.trim();
            }
            System.out.println("O texto nao pode ser vazio!");
        }
    }
}
