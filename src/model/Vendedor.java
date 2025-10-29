package model;

public class Vendedor extends Funcionario {
    private double comissao;

    public Vendedor(int id, String nome, double salarioBase, double comissao) {
        super(id, nome, salarioBase);
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + comissao;
    }

    @Override
    public String toString() {
        return super.toString() + " | Cargo: Vendedor | Salário total: R$ " + calcularSalario();
    }
}
