public class TesteNovosConstrutores {

    public static void main(String[] args) {

        Pessoa pessoa =
                new Pessoa("João", 37);

        Aluno aluno =
                new Aluno("Maria", 19);

        ProfessorHorista profHorista =
                new ProfessorHorista("Rodrigo", 45);

        ProfessorPesquisador profPesq =
                new ProfessorPesquisador("José", 50);

        profHorista.lecionar();
        profPesq.lecionar();
        profPesq.pesquisar();
    }
}