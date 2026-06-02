
public class VetorDinamico {

    private int[] elementos;
    private int quantidade;
    private int capacidade;

    public VetorDinamico() {
        this.capacidade = 4;
        this.elementos = new int[this.capacidade];
    }

    public boolean estaCheio() {
        return this.quantidade == this.capacidade;
    }

    public boolean estaVazio() {
        return this.quantidade == 0;
    }

    private void redimensionar(double valor) {
        int[] aux = new int[(int) (this.capacidade * valor)];

        for (int i = 0; i < this.quantidade; i++) {
            aux[i] = this.elementos[i];
        }

        this.elementos = aux;
        this.capacidade = (int) (this.capacidade * valor);
    }

    public void adicionar(int elemento) {
        if (estaCheio()) {
            redimensionar(2);
        }

        this.elementos[this.quantidade] = elemento;
        this.quantidade++;
    }

    public void remover() {
        if (!estaVazio()) {
            this.quantidade--;

            if (this.capacidade > 4 &&
                this.quantidade <= this.capacidade / 4) {
                redimensionar(0.5);
            }
        }
    }

    public void exibir() {
        System.out.printf(
            "Qtde: %d, Cap: %d\n",
            this.quantidade,
            this.capacidade
        );

        for (int i = 0; i < this.quantidade; i++) {
            System.out.print(this.elementos[i] + " ");
        }

        System.out.println();
    }
}