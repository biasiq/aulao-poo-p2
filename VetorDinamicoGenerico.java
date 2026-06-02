
public class VetorDinamicoGenerico<T> {

    private Object[] elementos;
    private int quantidade;
    private int capacidade;

    public VetorDinamicoGenerico() {
        this.capacidade = 4;
        this.elementos = new Object[this.capacidade];
    }

    private boolean estaCheio() {
        return quantidade == capacidade;
    }

    private void redimensionar(double valor) {

        Object[] aux =
                new Object[(int)(capacidade * valor)];

        for (int i = 0; i < quantidade; i++) {
            aux[i] = elementos[i];
        }

        elementos = aux;
        capacidade = (int)(capacidade * valor);
    }

    public void adicionar(T elemento) {

        if (estaCheio()) {
            redimensionar(2);
        }

        elementos[quantidade] = elemento;
        quantidade++;
    }

    public void exibir() {

        for (int i = 0; i < quantidade; i++) {
            System.out.println(elementos[i]);
        }
    }
}
