package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioService {

    private List<Funcionario> funcionarios = new ArrayList<>();
    private int proximoId = 1;

    // CREATE
    public void cadastrarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
    }

    // READ
    public List<Funcionario> listarFuncionarios() {
        return funcionarios;
    }

    // UPDATE
    public boolean atualizarFuncionario(int id, String novoNome, double novoSalarioBase) {
        for (Funcionario f : funcionarios) {
            if (f.getId() == id) {
                f.setNome(novoNome);
                f.setSalarioBase(novoSalarioBase);
                return true;
            }
        }
        return false;
    }

    // DELETE
    public boolean removerFuncionario(int id) {
        return funcionarios.removeIf(f -> f.getId() == id);
    }

    public int gerarId() {
        return proximoId++;
    }
}
