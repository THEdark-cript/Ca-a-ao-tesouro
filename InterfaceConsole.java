public class InterfaceConsole {
    public void mostrarMensagem(String msg) {
        System.out.println(msg);
    }

    public void mostrarPosicao(Jogador jogador) {
        System.out.println("\nVocê está na posição (" + jogador.getX() + "," + jogador.getY() + ")");
    }

    public void mostrarResultado(ElementoTabuleiro elemento, int pontos) {
        System.out.println("Você encontrou: " + elemento.simbolo() + " (Pontos: " + pontos + ")");
    }

    public void mostrarPontuacao(Jogador jogador) {
        System.out.println("Pontos atuais: " + jogador.getPontos());
    }

    public void mostrarTabuleiro(Tabuleiro tabuleiro, Jogador jogador) {
    for (int i = 0; i < tabuleiro.getTamanho(); i++) {
        for (int j = 0; j < tabuleiro.getTamanho(); j++) {
            if (i == jogador.getX() && j == jogador.getY()) {
                System.out.print("🙂 "); // posição do jogador
            } else {
                System.out.print(tabuleiro.getElemento(i, j).simbolo() + " ");
            }
        }
        System.out.println();
    }
    }
}
