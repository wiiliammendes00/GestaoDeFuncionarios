package model;

public class Gerente extends Funcionario {
    private double bonus;

    public Gerente(int id, String nome, double salarioBase, double bonus) {
        super(id, nome, salarioBase);
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + bonus;
    }

    @Override
    public String toString() {
        return super.toString() + " | Cargo: Gerente | Salário total: R$ " + calcularSalario();
    }
}
