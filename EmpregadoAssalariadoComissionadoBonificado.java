public class EmpregadoAssalariadoComissionadoBonificado
        extends EmpregadoAssalariadoComissionado {

    private double bonus;

    public EmpregadoAssalariadoComissionadoBonificado(
            double salario,
            double comissao,
            double bonus) {

        super(salario, comissao);
        this.bonus = bonus;
    }

    @Override
    public double calculaSalario() {
        return salario +
               salario * comissao +
               bonus;
    }
}