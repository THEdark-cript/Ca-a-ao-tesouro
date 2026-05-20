import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Jogo {
    private Tabuleiro tabuleiro;
    private Jogador jogador;
    private InterfaceConsole console;
    private Set<String> visitados;

    public Jogo() {
        tabuleiro = new Tabuleiro();
        jogador = new Jogador();
        console = new InterfaceConsole();
        visitados = new HashSet<>();
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        int movimentos = 0;

        console.mostrarMensagem("🎯 Bem-vindo ao Caça ao Tesouro!");

        while (movimentos < 10) {
            // mostra posição e tabuleiro
            console.mostrarPosicao(jogador);
            console.mostrarTabuleiro(tabuleiro, jogador);

            String pos = jogador.getX() + "," + jogador.getY();

            if (!visitados.contains(pos)) {
                ElementoTabuleiro elemento = tabuleiro.getElemento(jogador.getX(), jogador.getY());
                int resultado = elemento.interagir();
                jogador.adicionarPontos(resultado);
                visitados.add(pos);
                console.mostrarResultado(elemento, resultado);
            } else {
                console.mostrarMensagem("⚠️ Você já esteve aqui.");
            }

            console.mostrarPontuacao(jogador);
            console.mostrarMensagem("Mover (W/A/S/D): ");
            String move = scanner.next().toUpperCase();

            switch (move) {
                case "W": jogador.mover(Direcao.NORTE, tabuleiro.getTamanho()); break;
                case "S": jogador.mover(Direcao.SUL, tabuleiro.getTamanho()); break;
                case "A": jogador.mover(Direcao.OESTE, tabuleiro.getTamanho()); break;
                case "D": jogador.mover(Direcao.LESTE, tabuleiro.getTamanho()); break;
                default: console.mostrarMensagem("Movimento inválido.");
            }

            movimentos++;
        }

        console.mostrarMensagem("🎮 Fim de jogo! Você fez " + jogador.getPontos() + " pontos.");
    }
}
