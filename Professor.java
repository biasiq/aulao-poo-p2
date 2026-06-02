public class Professor extends Pessoa {

    private int matricula;

    public Professor(String nome, int idade) {
        super(nome, idade);
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void lecionar() {
        System.out.println(getNome() + " lecionando...");
    }
}