package app;

import model.*;
import service.FuncionarioService;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FuncionarioService service = new FuncionarioService();

        int opcao;

        do {
            System.out.println("\n=== Sistema de Gestão de Funcionários ===");
            System.out.println("1. Cadastrar funcionário");
            System.out.println("2. Listar funcionários");
            System.out.println("3. Atualizar funcionário");
            System.out.println("4. Remover funcionário");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpa o buffer

            switch (opcao) {
                case 1 -> {
                    System.out.println("\n--- Cadastro ---");
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Salário base: ");
                    String salarioStr = sc.next().replace(",", ".");
                    double salario = Double.parseDouble(salarioStr);

                    System.out.print("Tipo (1-Gerente | 2-Vendedor): ");
                    int tipo = sc.nextInt();
                    sc.nextLine();

                    Funcionario novoFuncionario = null;

                    if (tipo == 1) {
                        System.out.print("Bônus do gerente: ");
                        String bonusStr = sc.next().replace("%", "").replace(",", ".");
                        double bonus = Double.parseDouble(bonusStr);
                        novoFuncionario = new Gerente(service.gerarId(), nome, salario, bonus);

                    } else if (tipo == 2) {
                        System.out.print("Comissão do vendedor: ");
                        String comissaoStr = sc.next().replace("%", "").replace(",", ".");
                        double comissao = Double.parseDouble(comissaoStr);
                        novoFuncionario = new Vendedor(service.gerarId(), nome, salario, comissao);
                    } else {
                        System.out.println("Tipo inválido!");
                    }

                    if (novoFuncionario != null) {
                        service.cadastrarFuncionario(novoFuncionario);
                        System.out.println("Funcionário cadastrado com sucesso!");
                    }
                }

                case 2 -> {
                    System.out.println("\n--- Lista de Funcionários ---");
                    List<Funcionario> lista = service.listarFuncionarios();
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum funcionário cadastrado.");
                    } else {
                        double totalFolha = 0;
                        for (Funcionario f : lista) {
                            System.out.println(f);
                            totalFolha += f.calcularSalario();
                        }

                        System.out.println("\n--- Resumo ---");
                        System.out.println("Total de funcionários: " + lista.size());
                        System.out.printf("Total da folha de pagamento: R$ %.2f%n", totalFolha);
                    }
                }

                case 3 -> {
                    System.out.println("\n--- Atualizar Funcionário ---");
                    System.out.print("Informe o ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Novo nome: ");
                    String novoNome = sc.nextLine();

                    System.out.print("Novo salário base: ");
                    String novoSalarioStr = sc.next().replace(",", ".");
                    double novoSalario = Double.parseDouble(novoSalarioStr);

                    boolean atualizado = service.atualizarFuncionario(id, novoNome, novoSalario);
                    System.out.println(atualizado ? "Atualizado com sucesso!" : "Funcionário não encontrado.");
                }

                case 4 -> {
                    System.out.println("\n--- Remover Funcionário ---");
                    System.out.print("Informe o ID: ");
                    int id = sc.nextInt();
                    boolean removido = service.removerFuncionario(id);
                    System.out.println(removido ? "Removido com sucesso!" : "Funcionário não encontrado.");
                }

                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
