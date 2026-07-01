public class TestJogoDaVelha {
    public static void main(String[] args) {
        boolean hasErrors = false;

        // --- Test Jogador ---
        System.out.println("Testing Jogador...");
        Jogador jogador = new Jogador("Teste Humano", 'X');
        if (!jogador.getNome().equals("Teste Humano") || jogador.getSimbolo() != 'X') {
            System.err.println("Test failed: Jogador attributes not matching");
            hasErrors = true;
        }

        // --- Test Tabuleiro ---
        System.out.println("Testing Tabuleiro - Valid and Invalid moves...");
        Tabuleiro tabuleiro = new Tabuleiro();
        if (!tabuleiro.jogar('X', 0, 0)) {
            System.err.println("Test failed: Valid move was rejected");
            hasErrors = true;
        }
        if (tabuleiro.jogar('O', 0, 0)) {
            System.err.println("Test failed: Accepted move over an existing symbol");
            hasErrors = true;
        }
        if (tabuleiro.jogar('X', 3, 3) || tabuleiro.jogar('X', -1, 0)) {
            System.err.println("Test failed: Accepted out of bounds move");
            hasErrors = true;
        }

        System.out.println("Testing Tabuleiro - Vencedor Horizontal...");
        Tabuleiro tHorizontal = new Tabuleiro();
        tHorizontal.jogar('O', 1, 0);
        tHorizontal.jogar('O', 1, 1);
        tHorizontal.jogar('O', 1, 2);
        if (!tHorizontal.haUmVencedor() || tHorizontal.getSimboloVencedor() != 'O') {
            System.err.println("Test failed: Horizontal win not detected correctly");
            hasErrors = true;
        }

        System.out.println("Testing Tabuleiro - Vencedor Diagonal...");
        Tabuleiro tDiagonal = new Tabuleiro();
        tDiagonal.jogar('X', 0, 0);
        tDiagonal.jogar('X', 1, 1);
        tDiagonal.jogar('X', 2, 2);
        if (!tDiagonal.haUmVencedor() || tDiagonal.getSimboloVencedor() != 'X') {
            System.err.println("Test failed: Diagonal win not detected correctly");
            hasErrors = true;
        }
        
        System.out.println("Testing Tabuleiro - Empate (Velha)...");
        Tabuleiro tVelha = new Tabuleiro();
        tVelha.jogar('X', 0, 0); tVelha.jogar('O', 0, 1); tVelha.jogar('X', 0, 2);
        tVelha.jogar('O', 1, 0); tVelha.jogar('X', 1, 1); tVelha.jogar('X', 1, 2);
        tVelha.jogar('O', 2, 0); tVelha.jogar('X', 2, 1); tVelha.jogar('O', 2, 2);
        
        if (tVelha.haUmVencedor()) {
            System.err.println("Test failed: False win detected on tied board");
            hasErrors = true;
        }
        if (!tVelha.todasAsCasasPreenchidas()) {
            System.err.println("Test failed: Full board not detected as full");
            hasErrors = true;
        }

        if (hasErrors) {
            System.err.println("Some tests failed. Check the output above.");
            System.exit(1);
        } else {
            System.out.println("All basic tests passed successfully!");
        }
    }
}
