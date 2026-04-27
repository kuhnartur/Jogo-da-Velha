package JogoDaVelha;

public class JogoDaVelha {

    private char[][] tabuleiro;
    private int tamanho;

    public JogoDaVelha(int tamanho) {
        this.tamanho = tamanho;
        tabuleiro = new char[tamanho][tamanho];

        // Inicializa com espaço vazio
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                tabuleiro[i][j] = ' ';
            }
        }
    }

    public boolean realizaJogada(int linha, int coluna, char simbolo) {
        if (tabuleiro[linha][coluna] != ' ') {
            return false;
        }

        tabuleiro[linha][coluna] = simbolo;
        return true;
    }

    public boolean verificaGanhador() {

        // Verifica linhas
        for (int i = 0; i < tamanho; i++) {
            char primeiro = tabuleiro[i][0];
            if (primeiro == ' ') continue;

            boolean ganhou = true;
            for (int j = 1; j < tamanho; j++) {
                if (tabuleiro[i][j] != primeiro) {
                    ganhou = false;
                    break;
                }
            }
            if (ganhou) return true;
        }

        // Verifica colunas
        for (int j = 0; j < tamanho; j++) {
            char primeiro = tabuleiro[0][j];
            if (primeiro == ' ') continue;

            boolean ganhou = true;
            for (int i = 1; i < tamanho; i++) {
                if (tabuleiro[i][j] != primeiro) {
                    ganhou = false;
                    break;
                }
            }
            if (ganhou) return true;
        }

        // Diagonal principal
        char primeiro = tabuleiro[0][0];
        if (primeiro != ' ') {
            boolean ganhou = true;
            for (int i = 1; i < tamanho; i++) {
                if (tabuleiro[i][i] != primeiro) {
                    ganhou = false;
                    break;
                }
            }
            if (ganhou) return true;
        }

        // Diagonal secundária
        primeiro = tabuleiro[0][tamanho - 1];
        if (primeiro != ' ') {
            boolean ganhou = true;
            for (int i = 1; i < tamanho; i++) {
                if (tabuleiro[i][tamanho - 1 - i] != primeiro) {
                    ganhou = false;
                    break;
                }
            }
            if (ganhou) return true;
        }

        return false;
    }

    public String toString() {
        String s = "";

        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                s += "[" + tabuleiro[i][j] + "]";
            }
            s += "\n";
        }

        return s;
    }
}