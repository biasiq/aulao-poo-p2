// o ideal seria ter duas classes em arquivos separados, a classe Personagem e a Jogo/TestePersonagem, mas para fins didaticos as duas estão nesse arquivo
// classe personagem
class Personagem {

    //atributos
    private String nome;
    private int vida;
    private int ataque;

    // construtor
    public Personagem(String nome, int vida, int ataque) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
    }

    //métodos
    public void atacar(Personagem alvo) {
        System.out.println(this.nome + " atacou " + alvo.getNome());
        alvo.setVida(alvo.getVida() - this.ataque);
    }

    public void mostrarStatus() {
        System.out.println("Nome: " + nome + " | Vida: " + vida);
    }

    // getters
    public String getNome() {
        return nome;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getVida() {
        return vida;
    }

    //setters
    public void setVida(int vida) {
        if (vida < 0) {
            this.vida = 0;
        } else {
            this.vida = vida;
        }
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }
}

// main
public class Jogo {
    public static void main(String[] args) {

        // instanciação de objetos
        Personagem jogador = new Personagem("Capitão America", 100, 20);
        Personagem inimigo = new Personagem("Homem de Ferro", 80, 15);

        // status antes da briga
        jogador.mostrarStatus();
        inimigo.mostrarStatus();

        System.out.println("\n--- Briga ---");

        // chamada de metodos
        jogador.atacar(inimigo);
        inimigo.atacar(jogador);

        System.out.println("\n--- Status Final ---");

        jogador.mostrarStatus();
        inimigo.mostrarStatus();
    }
}
