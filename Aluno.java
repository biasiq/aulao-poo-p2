

public class Aluno extends Pessoa {

    private int ra;

    public Aluno(String nome, int idade) {
        super(nome, idade);
        System.out.println("Construindo Aluno...");
    }

    public int getRa() {
        return ra;
    }

    public void setRa(int ra) {
        this.ra = ra;
    }
}