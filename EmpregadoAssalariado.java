public class EmpregadoAssalariado extends Empregado {

    protected double salario;

    public EmpregadoAssalariado(double salario) {
        this.salario = salario;
    }

    @Override
    public double calculaSalario() {
        return salario;
    }
}