import java.util.Random;

public class Tabuleiro {
    private final int TAM = 6;
    private ElementoTabuleiro[][] matriz;

    public Tabuleiro() {
        matriz = new ElementoTabuleiro[TAM][TAM];
        preencher();
    }

    private void preencher() {
        for (int i = 0; i < TAM; i++)
            for (int j = 0; j < TAM; j++)
                matriz[i][j] = new Vazio();

        posicionar(new Tesouro(), 3);
        posicionar(new Armadilha(), 3);
    }

    private void posicionar(ElementoTabuleiro elemento, int quantidade) {
        Random rand = new Random();
        int colocados = 0;
        while (colocados < quantidade) {
            int i = rand.nextInt(TAM);
            int j = rand.nextInt(TAM);
            if (matriz[i][j] instanceof Vazio) {
                
                if (elemento instanceof Tesouro) matriz[i][j] = new Tesouro();
                else if (elemento instanceof Armadilha) matriz[i][j] = new Armadilha();
                colocados++;
            }
        }
    }

    public ElementoTabuleiro getElemento(int x, int y) {
        return matriz[x][y];
    }

    public int getTamanho() { return TAM; }
}
