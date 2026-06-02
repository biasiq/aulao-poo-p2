public class AlunoDeGraduacao extends Aluno {

    private double nota1;
    private double nota2;
    private double notaFinal;

    public AlunoDeGraduacao(String nome, int idade) {
        super(nome, idade);
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }
}