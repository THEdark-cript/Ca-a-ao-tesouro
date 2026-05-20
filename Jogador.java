public class Jogador {
    private int x, y;
    private int pontos;

    public Jogador() {
        this.x = 0;
        this.y = 0;
        this.pontos = 0;
    }

    public void mover(Direcao direcao, int limite) {
        switch (direcao) {
            case NORTE: if (x > 0) x--; break;
            case SUL:   if (x < limite - 1) x++; break;
            case OESTE: if (y > 0) y--; break;
            case LESTE: if (y < limite - 1) y++; break;
        }
    }

    public void adicionarPontos(int valor) {
        pontos += valor;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getPontos() { return pontos; }
}
