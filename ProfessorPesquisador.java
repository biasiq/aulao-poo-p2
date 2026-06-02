public class ProfessorPesquisador extends Professor {

    public ProfessorPesquisador(String nome, int idade) {
        super(nome, idade);
    }

    public void pesquisar() {
        System.out.println("Pesquisando...");
    }
}