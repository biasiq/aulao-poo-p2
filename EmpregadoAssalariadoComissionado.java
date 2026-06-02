public class EmpregadoAssalariadoComissionado
        extends EmpregadoAssalariado {

    protected double comissao;

    public EmpregadoAssalariadoComissionado(
            double salario,
            double comissao) {

        super(salario);
        this.comissao = comissao;
    }

    @Override
    public double calculaSalario() {
        return salario + salario * comissao;
    }
}
