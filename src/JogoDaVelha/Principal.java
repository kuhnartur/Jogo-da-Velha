package JogoDaVelha;

import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do Jogador 1: ");
        Jogador j1 = new Jogador(sc.nextLine());

        System.out.print("Nome do Jogador 2: ");
        Jogador j2 = new Jogador(sc.nextLine());

        System.out.print("Tamanho do tabuleiro: ");
        int tamanho = sc.nextInt();

        String jogarNovamente = "s";
        Jogador vencedorFinal = null;

        while (jogarNovamente.equalsIgnoreCase("s")) {

            JogoDaVelha jogo = new JogoDaVelha(tamanho);
            boolean temGanhador = false;
            int turno = 0;

            while (!temGanhador) {

                System.out.println(jogo);

                Jogador atual = (turno % 2 == 0) ? j1 : j2;
                char simbolo = (turno % 2 == 0) ? 'X' : 'O';

                System.out.println("Vez de " + atual.getNome() + " (" + simbolo + ")");

                System.out.print("Linha: ");
                int linha = sc.nextInt();

                System.out.print("Coluna: ");
                int coluna = sc.nextInt();

                if (!jogo.realizaJogada(linha, coluna, simbolo)) {
                    System.out.println("Jogada inválida! Tente novamente.");
                    continue;
                }

                temGanhador = jogo.verificaGanhador();

                if (temGanhador) {
                    System.out.println(jogo);
                    System.out.println("Vencedor: " + atual.getNome());
                    atual.adicionarPonto();
                    vencedorFinal = atual;
                    break;
                }

                turno++;
            }

            System.out.print("Desejam jogar novamente? (s/n): ");
            jogarNovamente = sc.next();
        }

        // Salvar resultado em arquivo
        try {
            FileWriter writer = new FileWriter("resultado.txt");
            if (vencedorFinal != null) {
                writer.write("Vencedor final: " + vencedorFinal.toString());
            } else {
                writer.write("Nenhum vencedor.");
            }
            writer.close();
            System.out.println("Resultado salvo em resultado.txt");
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo.");
        }

        sc.close();
    }
}